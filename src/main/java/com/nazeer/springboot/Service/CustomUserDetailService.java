package com.nazeer.springboot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.nazeer.springboot.Model.Register;
import com.nazeer.springboot.Repository.RegisterRepository;

public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private RegisterRepository registerRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Register register  = registerRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("user not found"));
		
		return User.builder()
				.username(register.getEmail())
				.password(register.getPassword())
				.roles(register.getRole())
				.build();
		
	}

}
