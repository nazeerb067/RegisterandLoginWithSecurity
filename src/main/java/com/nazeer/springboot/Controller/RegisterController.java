package com.nazeer.springboot.Controller;

import com.nazeer.springboot.Dto.OtpDto;
import com.nazeer.springboot.Model.Register;
import com.nazeer.springboot.Service.RegisterService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
public class RegisterController {
	@Autowired
	private RegisterService registerService;
	

    @PostMapping("/create")
    public ResponseEntity<?> createForm(@RequestBody Register register, HttpServletRequest request) {
        Register savedUser = registerService.RegisterForm(register, request);
        return ResponseEntity.ok("Registered successfully with ID: " + savedUser.getId());
    }
    
    @PostMapping("/verifyOTP")
    public ResponseEntity<?> verifyOtp(@Validated @RequestBody OtpDto dto)
    {
    	try
    	{
    		registerService.verifyOtp(dto);
    		return ResponseEntity.ok("Otp is verified Sucessfullly");
    	}catch( Exception ex)
    	{
    		return ResponseEntity.badRequest().body("Otp vetification is failed" + ex.getMessage());
    	}
    }
    
    @PostMapping("/resendOtp")
    public ResponseEntity<?> resendOtp(@RequestBody OtpDto dto)
    {
    	try
    	{
    		registerService.resendOtp(dto.getEmail());
    		return ResponseEntity.ok("Otp resent successfully");
    	}
    	catch(Exception ex)
    	{
    		return ResponseEntity.badRequest().body("failed to resend otp"+ ex.getMessage());
    	}
    }
    
    
    
   
}
