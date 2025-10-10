package ru.yandex.practicum.dto;

import lombok.ToString;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public record UserDetailsDto(String username, @ToString.Exclude String password,
                             List<SimpleGrantedAuthority> authorities) {
}
