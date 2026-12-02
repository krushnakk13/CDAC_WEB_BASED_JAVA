package example.spring.rest.security;

import org.springframework.security.config.Customizer;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class SpringRestSecurityProjectApplication {

    @Bean
    public UserDetailsService getUserDetailsService() {

        UserDetails details1 =
        User.withUsername("Ram").password(encoder().encode("Ram@123")).roles("ADMIN").build();

        UserDetails details2 =
        User.withUsername("Shyam").password(encoder().encode("Shyam@123")).roles("REGULAR").build();

        UserDetails details3 =
        User.withUsername("Geeta").password(encoder().encode("Geeta@123")).roles("ADMIN").build();

        UserDetails details4 =
        User.withUsername("Seeta").password(encoder().encode("Seeta@123")).roles("REGULAR").build();

        return new InMemoryUserDetailsManager(details1, details2, details3, details4);

    }

    @Bean
    public BCryptPasswordEncoder encoder() {

        return new BCryptPasswordEncoder(12);

    }

    @Bean
    public SecurityFilterChain getSecurityFilterChain(HttpSecurity http) throws Exception {
    	return
        http.authorizeHttpRequests(
                auth -> auth.requestMatchers("/greet").permitAll()
                .requestMatchers("/regular").hasAnyRole("REGULAR", "ADMIN")
                .requestMatchers("/admin").hasRole("ADMIN")
                .anyRequest().authenticated()
        )
        .csrf(csrf -> csrf.disable())
        .formLogin(Customizer.withDefaults())
        .httpBasic(Customizer.withDefaults())
        .build();
        

    }

    public static void main(String[] args) {

        SpringApplication.run(SpringRestSecurityProjectApplication.class, args);

    }

}