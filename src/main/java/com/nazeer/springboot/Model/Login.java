package com.nazeer.springboot.Model;

import jakarta.persistence.Entity;
import lombok.Data;


import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Data
@Table(name = "login")
public class Login {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long Id;
	
	@Column(nullable = false)
	private String email;
	
	private String password;
	
	 private String role;
	
	 private LocalDateTime loginTime;
	
	
	
	
	

}
