package com.aws.sample.springAwsDemo.services;

import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AwsUserDetails implements UserDetailsService {
	
	private Set<GrantedAuthority> set = new HashSet<>();
	
	private Logger log = LoggerFactory.getLogger(AwsUserDetails.class);

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		GrantedAuthority rolesAuthority = new SimpleGrantedAuthority("USER");
		set.add(rolesAuthority);
		log.info("username: "+username);
		return  new org.springframework.security.core.userdetails.User("Surya1109", "Surya@456", set); // It is from DB Data
	}

}
