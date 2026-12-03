
package com.soit.inventoryapp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder) {

        UserDetails manager = User.builder()
                .username("manager")
                .password(passwordEncoder.encode("Manager123!"))
                .roles("MANAGER")
                .build();

        UserDetails employee = User.builder()
                .username("employee")
                .password(passwordEncoder.encode("Employee123!"))
                .roles("EMPLOYEE")
                .build();

        UserDetails management = User.builder()
                .username("management")
                .password(passwordEncoder.encode("Management123!"))
                .roles("MANAGEMENT")
                .build();

        return new InMemoryUserDetailsManager(
                manager, employee, management);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(configurer -> configurer

                        .requestMatchers("/login", "/css/**").permitAll()

                        .requestMatchers("/Inventory/delete")
                        .hasRole("MANAGER")

                        .requestMatchers(
                                "/Inventory/viewAddForm",
                                "/Inventory/viewUpdateForm",
                                "/Inventory/save")
                        .hasAnyRole("MANAGER", "EMPLOYEE")

                        .requestMatchers("/Inventory/list", "/")
                        .hasAnyRole("MANAGER", "EMPLOYEE", "MANAGEMENT")

                        .requestMatchers("/Inventory/reports")
                        .hasAnyRole("MANAGER", "MANAGEMENT")

                        .anyRequest().denyAll()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/Inventory/list", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );

        return http.build();
    }
}

