package ru.yandex.practicum.api;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.yandex.practicum.client.AccountClient;
import ru.yandex.practicum.dto.NewUserDto;
import ru.yandex.practicum.dto.NotificationDTO;
import ru.yandex.practicum.dto.UserFullDto;
import ru.yandex.practicum.error.exception.IncorrectRequestException;
import ru.yandex.practicum.kafka.producer.NotificationProducer;

import java.security.Principal;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@Slf4j
public class AccountServiceController {

    private final AccountClient accountClient;
    private final PasswordEncoder passwordEncoder;
    private final NotificationProducer notificationProducer;
    private final MeterRegistry meterRegistry;

    @GetMapping("/signup")
    public String getSignUp() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signUp(@RequestParam String login,
                         @RequestParam String password,
                         @RequestParam String confirm_password,
                         @RequestParam String name,
                         @RequestParam String birthdate) {
        if (!password.equals(confirm_password)) {
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Password does not match password confirmation")
                            .build()
            );
            throw new IncorrectRequestException("Wrong password confirmation");
        }
        password = passwordEncoder.encode(password);
        NewUserDto newUserDto = NewUserDto.builder()
                .email(login)
                .password(password)
                .name(name)
                .birthDate(LocalDate.parse(birthdate))
                .build();
        accountClient.saveUserDto(newUserDto);
        return "redirect:/main";
    }

    @GetMapping("/main")
    public String getMainPage(Principal principal, Model model) {
        log.info("getMainPage for {}", principal.getName());
        UserFullDto userFullDto = accountClient.getCurrentUserDto(principal.getName());
        model.addAttribute("login", userFullDto.getEmail());
        model.addAttribute("name", userFullDto.getName());
        model.addAttribute("birthdate", userFullDto.getBirthDate());
        model.addAttribute("accounts", userFullDto.getAccounts());
        model.addAttribute("users", accountClient.getAllUsers().getUsers());
        model.addAttribute("currency", accountClient.getAllCurrencies());
        return "main";
    }

    @PostMapping("/user/{login}/editPassword")
    public String editUserPassword(@PathVariable String login,
                                   @RequestParam String password,
                                   @RequestParam String confirm_password,
                                   Principal principal) {
        if (!login.equals(principal.getName())) {
            notificationProducer.notify(NotificationDTO.builder().email(login).message("").build());
            throw new IncorrectRequestException("Not current user login");
        }
        if (!password.equals(confirm_password)) {
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Password does not match password confirmation")
                            .build()
            );
            throw new IncorrectRequestException("Wrong password confirmation");
        }
        if (!accountClient.updateUserPassword(login, password)) {
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Error while changing password")
                            .build()
            );
            System.out.println("passwordChangeError");
        }
        return "redirect:/main";
    }

    @PostMapping("/user/{login}/editUserAccounts")
    public String updateUser(@PathVariable String login,
                             @RequestParam(required = false) String name,
                             @RequestParam(required = false) String birthdate,
                             @RequestParam(required = false) String account,
                             Principal principal) {
        if (!login.equals(principal.getName())) {
            wrongLoginMeter(login);
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Login does not match current authorized user")
                            .build()
            );
            throw new IncorrectRequestException("Not current user login");
        }
        if (!accountClient.updateUser(login, name, birthdate)) {
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Error while updating user info")
                            .build()
            );
            System.out.println("updateUserError");
        }
        if (!accountClient.changeAccount(login, account)) {
            notificationProducer.notify(
                    NotificationDTO.builder()
                            .email(login)
                            .message("Error while changing account info")
                            .build()
            );
            System.out.println("changeAccountError");
        }
        return "redirect:/main";
    }

    private void wrongLoginMeter(String login) {
        meterRegistry.counter("wrong_login_total").increment();
        meterRegistry.counter("wrong_login", "login", login).increment();
    }

}
