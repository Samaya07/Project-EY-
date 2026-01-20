package com.sam.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.sam.model.User;
import com.sam.repository.UserRepository;

@Configuration
public class CurrentUserUtil {

	@Autowired
	private UserRepository userRepo;
	
	public User getUser()
	{
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if(auth == null || !auth.isAuthenticated())
		{
			return null;
		}
		User user = userRepo.findByUsername(auth.getName()).orElse(null);
		return user;
	}
}
