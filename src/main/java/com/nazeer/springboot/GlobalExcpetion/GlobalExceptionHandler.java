package com.nazeer.springboot.GlobalExcpetion;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nazeer.springboot.Exception.EmailAlreadyExistsException;
import com.nazeer.springboot.Exception.PasswordMismatchException;
import com.nazeer.springboot.Exception.UserAlreadyExistsException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<Map<String, Object>> handleEmailAlreadyException(EmailAlreadyExistsException ex, HttpServletRequest request)
	{
		Map<String, Object> obj = new HashMap();
		
		obj.put("TimeStamp", LocalDateTime.now());
		obj.put("status", HttpStatus.CONFLICT.value());
		obj.put("error", "Conflict");
		obj.put("message", ex.getMessage());
		obj.put("path", request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(obj);
		
	}
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<Map<String, Object>> handleUserAlreadyException(UserAlreadyExistsException ex, HttpServletRequest request)
	{

		Map<String, Object> obj = new HashMap();
		
		obj.put("TimeStamp", LocalDateTime.now());
		obj.put("status", HttpStatus.CONFLICT.value());
		obj.put("error", "Conflict");
		obj.put("message", ex.getMessage());
		obj.put("path", request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(obj);
		
	}
	
	public ResponseEntity<Map<String, Object>> handlePasswordExcepion(PasswordMismatchException ex, HttpServletRequest request )
	{

		Map<String, Object> obj = new HashMap();
		
		obj.put("TimeStamp", LocalDateTime.now());
		obj.put("status", HttpStatus.BAD_REQUEST.value());
		obj.put("error", "Conflict");
		obj.put("message", ex.getMessage());
		obj.put("path", request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(obj);
		
		
	}
	 

}
