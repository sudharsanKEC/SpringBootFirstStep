package com.example.spring_boot_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // used to customize the existing security features of spring
public class SecurityConfig {

    @Bean // marking the
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        // the below is used to determine whether we should config an authentication or not for every URL endpoint APIs in our project
        http.authorizeHttpRequests(auth ->
            auth.requestMatchers("/api/users/**").authenticated()
            // the "/api/users/**" is saying that for all the URLs starting with /api/users/ we should authenticat
            .requestMatchers("/").permitAll()
                // all the requests for /home will be permitted
             // all other requests will be denied, note: all other requests will be denied, so when requested it neither accessible and nor authenticated!
             .anyRequest().permitAll()
        )
                .formLogin(form -> form.permitAll())
        ;
        return http.build();
    }
}
