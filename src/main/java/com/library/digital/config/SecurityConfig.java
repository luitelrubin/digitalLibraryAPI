package com.library.digital.config;

import com.library.digital.exception.BadRequestException;
import com.library.digital.model.User;
import com.library.digital.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    private final String baseUrl = "/api/v1/books/**";
    private final UserService userService;

    // Constructor
    public SecurityConfig(UserService userService){this.userService=userService;}

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Allow unrestricted access to safe methods
                        .requestMatchers(HttpMethod.GET, baseUrl).permitAll()
                        .requestMatchers(HttpMethod.HEAD, baseUrl).permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, baseUrl).permitAll()
                        // Restrict access of unsafe methods to admin
                        .requestMatchers(HttpMethod.POST, baseUrl).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, baseUrl).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, baseUrl).hasRole("ADMIN")
                        .requestMatchers("/actuator/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                // disabling csrf for allowing json in post request body
                .csrf(csrf -> csrf.disable())
                .httpBasic(basic->basic.authenticationEntryPoint((request, response, authException) -> {
                    response.setContentType("application/json");
                    response.setStatus(401);
                    String message = authException.getCause() instanceof UsernameNotFoundException
                            ? authException.getCause().getMessage()
                            : authException.getMessage();
                    response.getWriter().write("{\"error\": \"" + authException.getCause().getMessage()+ "\"}");
                }))
                .formLogin(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        return username -> {
            User user = userService.findByUsername(username);
            if(user==null){
                throw new UsernameNotFoundException("User not found");
            }
            UserDetails userDetails = org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRole())
                    .build();
            return userDetails;
        };
    }

}
