package com.post_hub.iam_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
// Аннотация делает класс конфигурационным и определяет настройки безопасности приложения
@EnableWebSecurity
// Включает механизм веб-безопасности Spring Security. Регистрирует фильтры безопасности (цепь FilterChain), через которые проходит каждый http запрос
public class SecurityConfig {

    @Bean // бин определяется, как буду обрабатываться запросы и какие эндпоинты защищены, а какие похуй
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // отключение защиты от CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // механизм описания, какие URL и кто может вызывать
                );

        return http.build(); // фиксирует настройку и возвращает готовую цепочку
    }
    // метод используется для настройки правил безопасности

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // с помощью BCrypt каждый пароль будет хэшироваться при сохранении в базу
    }
}

// Тестовая строка

