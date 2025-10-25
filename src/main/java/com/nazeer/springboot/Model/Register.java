package com.nazeer.springboot.Model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "Register")
public class Register {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	@Column(nullable = false)
	private String fullName;
	@Column(nullable = false)
	private String username;
	
	@Column(nullable=false, unique = true)
	private String email;
	
	@Column(nullable=false )
	private String Password;
	
	private String confirmPassword;
	
	@Column(nullable = false, unique=true)
	private String PhoneNumber;
	
	@Column(nullable = false)
	private String Address;
	
	@Column(name = "otp_verified")
    private boolean otpVerified; 
	
	@Column(nullable = false)
	private String role;

	
	
	
}
