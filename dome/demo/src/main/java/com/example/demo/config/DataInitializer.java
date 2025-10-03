package com.example.demo.config;

import com.example.demo.model.AppUser;
import com.example.demo.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initUsers(AppUserRepository repo, PasswordEncoder encoder) {
		return args -> {
			repo.findByUsername("admin").orElseGet(() -> {
				AppUser u = new AppUser();
				u.setUsername("admin");
				u.setPassword(encoder.encode("password"));
				u.setEnabled(true);
				return repo.save(u);
			});
		};
	}
}

