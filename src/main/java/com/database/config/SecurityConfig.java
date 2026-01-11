package com.database.config;


import java.beans.Encoder;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.database.service.CustomAuthService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth->auth
				.requestMatchers("/login","/Register").permitAll()
				.anyRequest().authenticated()
				).formLogin(form->form
		.loginPage("/login")
		.loginProcessingUrl("/dologin")
		.defaultSuccessUrl("/home",true));
		return http.build();
	}
	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder(12);
	}
	
	@Bean
	public UserDetailsService userdetailservice() {
		return new CustomAuthService();
	}
	@SuppressWarnings("deprecation")
	@Bean
	public DaoAuthenticationProvider authmanager() {
		DaoAuthenticationProvider auth= new DaoAuthenticationProvider();
		auth.setUserDetailsService(userdetailservice());
	    auth.setPasswordEncoder(new BCryptPasswordEncoder(12));
			return auth;
		} 
		
	}

