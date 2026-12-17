
package com.spb.config;

import com.spb.service.PortalUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            PortalUserDetailsService service,
            PasswordEncoder encoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(service);
        provider.setPasswordEncoder(encoder);

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/login.html",
                                "/register.html",
                                "/apply.html",
                                "/css/**",
                                "/js/**",
                                "/api/auth/register",
                                "/api/jobs/**",
                                "/error"
                        ).permitAll()

                        // Applicant: view only own applications
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/applications/my"
                        ).hasRole("APPLICANT")

                        // Applicant: submit application
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/applications"
                        ).hasRole("APPLICANT")

                        // Admin: view all applications
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/applications/**"
                        ).hasRole("ADMIN")

                        // Admin: update application status
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/applications/**"
                        ).hasRole("ADMIN")

                        // Admin dashboard
                        .requestMatchers("/admin.html")
                        .hasRole("ADMIN")

                        .requestMatchers("/api/auth/me")
                        .authenticated()

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login.html")
                        .loginProcessingUrl("/login")

                        .successHandler((req, res, auth) -> {
                            res.setStatus(200);
                            res.setContentType("application/json");
                            res.getWriter().write(
                                    "{\"message\":\"Login successful\"}"
                            );
                        })

                        .failureHandler((req, res, ex) -> {
                            res.setStatus(401);
                            res.setContentType("application/json");
                            res.getWriter().write(
                                    "{\"message\":\"Invalid credentials\"}"
                            );
                        })

                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler((req, res, auth) ->
                                res.setStatus(200)
                        )
                )

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((req, res, error) ->
                                res.sendError(401)
                        )
                        .accessDeniedHandler((req, res, error) ->
                                res.sendError(403)
                        )
                );

        return http.build();
    }
}
