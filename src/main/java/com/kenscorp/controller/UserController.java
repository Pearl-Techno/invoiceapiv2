package com.kenscorp.controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.kenscorp.model.User;
import com.kenscorp.model.UserRole;
import com.kenscorp.service.UserService;

/**
 * Controller for handling user authentication and secured views.
 */
@Controller
@Secured({ "ADMIN", "USER" })
public class UserController implements UserDetailsService {

	@Autowired
	private UserService userService;

	/**
	 * GET /login - Show login form.
	 * Used during testing or when security redirects unauthenticated users.
	 */
	@RequestMapping(value = "/login", method = { RequestMethod.POST, RequestMethod.GET })
	public String login(@ModelAttribute("command") User user, BindingResult result) {
		return "login"; // Renders src/main/resources/templates/login.html
	}

	/**
	 * GET /loginme - Fallback login endpoint.
	 * Useful during test context loading or when redirect happens.
	 */
	@RequestMapping(value = "/loginme", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView loginme() {
		ModelAndView model = new ModelAndView();
		model.setViewName("dashboard");
		return model;
	}

	/**
	 * GET /dashboard - Secured dashboard view.
	 */
	@RequestMapping(value = "/dashboard", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView dashboard() {
		ModelAndView model = new ModelAndView();
		model.setViewName("dashboard");
		return model;
	}

	/**
	 * GET /logout - Show logout page (redirects to login).
	 */
	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String logoutme() {
		return "login";
	}

	/**
	 * GET /user/list - API endpoint to list all users (for testing only).
	 */
	@GetMapping("/user/list")
	public List<com.kenscorp.model.User> getAll() {
		System.out.println("User Controller getAll()");
		return userService.findAll();
	}

	/**
	 * Converts kenscorp.model.User to Spring Security's User object.
	 */
	private org.springframework.security.core.userdetails.User buildUserForAuthentication(
			com.kenscorp.model.User user,
			List<GrantedAuthority> authorities) {
		return new org.springframework.security.core.userdetails.User(
				user.getUsername(),
				user.getPassword(),
				user.isEnabled(),
				true,
				true,
				true,
				authorities);
	}

	/**
	 * Extract roles from user and convert them into GrantedAuthorities.
	 */
	private List<GrantedAuthority> buildUserAuthority(Set<UserRole> userRoles) {
		Set<GrantedAuthority> setAuths = new HashSet<>();
		for (UserRole role : userRoles) {
			setAuths.add(new SimpleGrantedAuthority(role.getRole()));
		}
		return new ArrayList<>(setAuths);
	}

	/**
	 * Load user details for Spring Security authentication.
	 */
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		com.kenscorp.model.User user = userService.findByUsername(username);

		if (user == null) {
			throw new UsernameNotFoundException("User not found");
		}

		List<GrantedAuthority> authorities = buildUserAuthority(user.getRoles());
		return buildUserForAuthentication(user, authorities);
	}
}