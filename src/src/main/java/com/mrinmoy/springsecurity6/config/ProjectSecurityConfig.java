package com.mrinmoy.springsecurity6.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectSecurityConfig {
	
	@Bean
	SecurityFilterChain defaultFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests((request) -> request
				.requestMatchers("/myAccount","/myBalance","/myCards","/myLoans").authenticated()
				.requestMatchers("/notices", "/contact", "/error").permitAll());
		http.formLogin(Customizer.withDefaults());
		http.httpBasic(Customizer.withDefaults());
		return http.build();
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails user = User.withUsername("user")
				.password("{bcrypt}$2a$12$5D1wnNNTH5h33gWEBOfV1.EIaZu.t5ajSY6suX2jZkTgLLI4lmVU2")
				.authorities("read").build(); //User@12345
		UserDetails admin = User.withUsername("admin")
				.password("{bcrypt}$2a$12$puh.p2JB.KFqftvQV/qSzO5Prq1K7GVZOLIG0L4GMqUJb4H8RAL/W")
				.authorities("admin").build(); //Admin@54321
		return new InMemoryUserDetailsManager(user, admin);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}

}
