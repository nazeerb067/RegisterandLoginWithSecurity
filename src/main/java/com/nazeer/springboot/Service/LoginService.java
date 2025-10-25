package com.nazeer.springboot.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nazeer.springboot.Model.Login;
import com.nazeer.springboot.Model.Register;
import com.nazeer.springboot.Repository.LoginRepository;
import com.nazeer.springboot.Repository.RegisterRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class LoginService {
	
	@Autowired 
	private RegisterRepository registerRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public Register authenticate (String email, String password) throws Exception
	
	{
		Register user  =  registerRepository.findByEmail(email).orElseThrow(() -> new Exception ("user is not found"));
		
		if(user == null)
		{
			throw new Exception("user is not found");
		}
		
		if(!passwordEncoder.matches(user.getPassword(), user.getPassword()))
		{
			throw new Exception ("Invalid password");
		}
		
		
		return  user;
		
		
	}



}
