package com.post_hub.iam_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
// Аннотация делает класс конфигурационным и определяет настройки безопасности приложения
@EnableWebSecurity
// Включает механизм веб-безопасности Spring Security. Регистрирует фильтры безопасности (цепь FilterChain), через которые проходит каждый http запрос
public class SecurityConfig {

    @Bean // бин определяется, как буду обрабатываться запросы и какие эндпоинты защищены, а какие похуй
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                );

        return http.build();
    }
    // метод используется для настройки правил безопасности
}

