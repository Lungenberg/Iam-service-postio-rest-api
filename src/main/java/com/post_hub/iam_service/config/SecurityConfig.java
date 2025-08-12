package com.post_hub.iam_service.config;

import com.post_hub.iam_service.IamServiceApplication;
import com.post_hub.iam_service.security.filter.JwtRequestFilter;
import com.post_hub.iam_service.security.handler.AccessRestrictionHandler;
import com.post_hub.iam_service.service.UserService;
import com.post_hub.iam_service.service.model.IamServiceUserRole;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


@Configuration
// Аннотация делает класс конфигурационным и определяет настройки безопасности приложения

@EnableWebSecurity
// Включает механизм веб-безопасности Spring Security. Регистрирует фильтры безопасности (цепь FilterChain), через которые проходит каждый http запрос

@EnableMethodSecurity
// Разрешаем управление доступом на уровне методов. Позволяет в контроллерах закрывать доступ к определённым методам

@RequiredArgsConstructor

public class SecurityConfig {
    private final JwtRequestFilter jwtRequestFilter;
    private final AccessRestrictionHandler accessRestrictionHandler;

    private static final String POST = "POST";
    private static final String GET = "GET";


    private static final AntPathRequestMatcher[] NOT_SECURED_URLS = new AntPathRequestMatcher[] {

            new AntPathRequestMatcher("/auth/login", POST),
            new AntPathRequestMatcher("/auth/register", POST),
            new AntPathRequestMatcher("/auth/refresh/token", GET),

            //new AntPathRequestMatcher("/v3/api-docs", GET),
            new AntPathRequestMatcher("/v3/api-docs/**"),
            new AntPathRequestMatcher("/swagger-ui/**"),
            new AntPathRequestMatcher("/swagger-ui.html"),
            new AntPathRequestMatcher("/actuator/**")
    };
    // список эндпоинтов, которые доступны без токена

    @Bean // бин определяется, как будут обрабатываться запросы и какие эндпоинты защищены, а какие похуй
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable) // отключение защиты от CSRF
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(NOT_SECURED_URLS).permitAll()

//                        .requestMatchers(get("/users/all")).hasAnyAuthority(adminAccessSecurityRoles())
//                        .requestMatchers(get("/posts/all")).hasAnyAuthority(adminAccessSecurityRoles())

                        .requestMatchers(post("/users/create")).hasAnyAuthority(adminAccessSecurityRoles())
                                // ограничиваем доступ к эндопоинтам и сразу проверяем наличие нужных админских ролей


                        .anyRequest().authenticated()
                )
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
                        .accessDeniedHandler(accessRestrictionHandler)
                )
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        // теперь перед каждым запросом проверяется jwt. Если токен корректный - токен проходит. Если нет, то всплывается ошидка

        return http.build(); // фиксирует настройку и возвращает готовую цепочку
    }
    // метод используется для настройки правил безопасности

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // с помощью BCrypt каждый пароль будет хэшироваться при сохранении в базу
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(UserService userService) {

        // userService для поиска юзера в базе
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder()); // сравнивает зашифрованные пароли
        daoAuthenticationProvider.setUserDetailsService(userService);
        return daoAuthenticationProvider;

    }

    @Bean
    public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    private String[] adminAccessSecurityRoles() {

        return new String[] {
                IamServiceUserRole.SUPER_ADMIN.name(),
                IamServiceUserRole.ADMIN.name()
        };
        // Метод возвращает массив из ролей, у которых есть доступ ко всем эндпоинтам
    }

    private static AntPathRequestMatcher get(String pattern) {
        return new AntPathRequestMatcher(pattern, GET);
    }
    // метод, который принимает путь к ресурсу и указывает, что он будет доступен по GET запросу

    private static AntPathRequestMatcher post(String pattern) {
        return new AntPathRequestMatcher(pattern, POST);
    }

}
// теперь Spring Security знает, как проверять пароли и где искать пользователей
