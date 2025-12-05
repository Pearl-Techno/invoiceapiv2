package com.kenscorp.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Custom implementation of UserDetailsService for loading user data during
 * authentication.
 */
@Service("userDetailsService")
@Transactional
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
	private UserService userService;

	/**
	 * Loads a user by username and builds their UserDetails object.
	 *
	 * @param username The username to load
	 * @return Spring Security UserDetails object
	 * @throws UsernameNotFoundException If no user found
	 */
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		com.kenscorp.model.User user = userService.findByUsername(username);

		if (user == null) {
			throw new UsernameNotFoundException("User " + username + " not found");
		}

		List<GrantedAuthority> authorities = buildUserAuthority(user.getRoles());

		return buildUserForAuthentication(user, authorities);
	}

	/**
	 * Convert custom User entity to Spring Security's built-in User object.
	 */
	private User buildUserForAuthentication(com.kenscorp.model.User user,
			List<GrantedAuthority> authorities) {
		return new User(
				user.getUsername(),
				user.getPassword(),
				user.isEnabled(),
				true,
				true,
				true,
				authorities);
	}

	/**
	 * Build list of authorities from user roles.
	 */
	private List<GrantedAuthority> buildUserAuthority(Set<com.kenscorp.model.UserRole> userRoles) {
		Set<GrantedAuthority> setAuths = new HashSet<>();

		for (com.kenscorp.model.UserRole role : userRoles) {
			setAuths.add(new SimpleGrantedAuthority(role.getRole()));
		}

		return new ArrayList<>(setAuths);
	}
}