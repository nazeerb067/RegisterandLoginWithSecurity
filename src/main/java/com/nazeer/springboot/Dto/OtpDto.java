package com.nazeer.springboot.Dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class OtpDto {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long Id;
	
	@NotBlank(message ="email is Required")
	@Email(message = "Invalid Email format")
	
	private String email;
	
	@NotNull(message = "OTP is required")
	private String otp;

}
