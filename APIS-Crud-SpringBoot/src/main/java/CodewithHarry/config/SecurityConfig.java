package CodewithHarry.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // For APIs. Do not disable in production without understanding CSRF
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/apiss/student/**").permitAll() // Allow public access
                .anyRequest().authenticated() // All other requests need auth
            )
            .httpBasic(Customizer.withDefaults()); // Use basic auth (optional)
        return http.build();
    }
}