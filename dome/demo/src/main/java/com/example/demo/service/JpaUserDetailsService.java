package com.example.demo.service;

import com.example.demo.repository.AppUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JpaUserDetailsService implements UserDetailsService {

	private final AppUserRepository userRepository;

	public JpaUserDetailsService(AppUserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRepository.findByUsername(username)
			.map(u -> new User(u.getUsername(), u.getPassword(), u.isEnabled(), true, true, true,
					List.of(new SimpleGrantedAuthority("ROLE_USER"))))
			.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
	}
}

