package com.practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final UserDetailsService userDetailsService;
    private final JwtFilter jwtFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {

	return httpSecurity.csrf(customizer -> customizer.disable()).authorizeHttpRequests(request -> request
		.requestMatchers("/api/users/**", "/api/students/**", "/api/teachers/**", "/api/admins/**",
			"/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/swagger-resources/**", "/webjars/**")
		.permitAll())
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/institutes/**").hasRole("ADMIN"))
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/questions/**").hasRole("TEACHER"))
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/tests/**").hasRole("TEACHER"))
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/courses/**").hasRole("TEACHER"))
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/courses/**").hasRole("STUDENT"))
//		.authorizeHttpRequests(request -> request.requestMatchers("/api/questions/**").hasRole("STUDENT"))
		.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();

    }

//    @Bean
//    UserDetailsService users() {
//	UserBuilder userBuilder = User.withDefaultPasswordEncoder();
//
//	UserDetails student = userBuilder.username("Krish").password("12345").roles("STUDENT").build();
//	UserDetails teacher = userBuilder.username("Paresh").password("54321").roles("TEACHER").build();
//	UserDetails admin = userBuilder.username("admin").password("12345").roles("ADMIN").build();
//
//	return new InMemoryUserDetailsManager(student, teacher, admin);
//    }

    @Bean
    AuthenticationProvider authenticationProvider() {
	DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
	provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());

	return provider;
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
	return configuration.getAuthenticationManager();
    }
}
