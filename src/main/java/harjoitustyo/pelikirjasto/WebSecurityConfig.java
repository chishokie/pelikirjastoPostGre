package harjoitustyo.pelikirjasto;

import harjoitustyo.pelikirjasto.service.UserDetailServiceImpl;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.Customizer;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class WebSecurityConfig {

    // Käyttäjätietojen hakupalvelu
    private final UserDetailServiceImpl userDetailServiceImpl;

    WebSecurityConfig(UserDetailServiceImpl userDetailServiceImpl) {
        this.userDetailServiceImpl = userDetailServiceImpl;
    }

    @Bean
    // Salasanojen salaaminen
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
            .userDetailsService(userDetailServiceImpl)

            // URL käyttöoikeudet
            .authorizeHttpRequests( authorize -> authorize
                    .requestMatchers("/css/**", "/images/**").permitAll()
                    .requestMatchers("/api/games/**").permitAll()
                    .requestMatchers("/api/users/**").permitAll()
                    .requestMatchers("/h2-console/**").permitAll()
                    .requestMatchers("/gamelist/**").permitAll()
                    .requestMatchers("/userlist/**").permitAll()
                    .requestMatchers("/index", "/signin", "/signup", "/register").permitAll()
                    .requestMatchers("/users/**").hasRole("ADMIN")
                    .anyRequest().authenticated()
            )

            .httpBasic(Customizer.withDefaults())
            .headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions
                    .disable()
                )
            )

            // Kirjautuminen
            .formLogin(formlogin -> formlogin
                .loginPage("/index")
                .loginProcessingUrl("/signin")
                .defaultSuccessUrl("/home", true)
                .failureUrl("/signin?error")
                .permitAll()
            )

            // Ulos kirjautuminen
            .logout(logout -> logout
                .logoutSuccessUrl("/index")
                .logoutSuccessUrl("/index?logout")
                .permitAll())

            // CSRF suojaus
            .csrf(csrf -> csrf
                .disable()
            );

        return http.build();
    }

}
