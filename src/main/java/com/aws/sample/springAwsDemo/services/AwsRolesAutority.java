package com.aws.sample.springAwsDemo.services;

import org.springframework.security.core.GrantedAuthority;

public class AwsRolesAutority implements GrantedAuthority{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1971119934680045297L;

	@Override
	public String getAuthority() {
		return "USER";
	}

}
