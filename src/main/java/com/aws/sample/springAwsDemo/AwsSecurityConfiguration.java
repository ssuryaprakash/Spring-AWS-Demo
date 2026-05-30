package com.aws.sample.springAwsDemo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.aws.sample.springAwsDemo.services.AwsAuthenticationEntryPoint;
import com.aws.sample.springAwsDemo.services.AwsUserDetails;

@Configuration
@EnableWebSecurity
public class AwsSecurityConfiguration {
	
	@Autowired
	private AwsAuthenticationEntryPoint awsAuthenticationEntryPoint;
	
	@Autowired
	private AwsUserDetails awsUserDetails;
	
	@Bean
	@Profile("local")
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
        		.requestMatchers("/aws/order/**").permitAll()
        		.requestMatchers("/aws/product/**").hasAuthority("USER")
            .anyRequest().authenticated()
        )
        .httpBasic(httpSec -> httpSec.authenticationEntryPoint(awsAuthenticationEntryPoint))
        .userDetailsService(awsUserDetails);
		
		return http.build();
	}
	
	@Bean
	@Profile("prod")
	public SecurityFilterChain securityDevFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(
				authHttp -> authHttp.requestMatchers("/aws/**").hasAuthority("USER").anyRequest().authenticated())
			.httpBasic(httpSec -> httpSec.authenticationEntryPoint(awsAuthenticationEntryPoint))
			.userDetailsService(name -> 
						new org.springframework.security.core.userdetails.User("Surya1109","Kiran@1109", List.of(new SimpleGrantedAuthority("USER")))
						);

		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return NoOpPasswordEncoder.getInstance();
	}

}
