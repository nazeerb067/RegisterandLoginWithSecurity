package com.nazeer.springboot.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nazeer.springboot.Model.Otp;

public interface OtpRepository  extends JpaRepository<Otp, Long>{
	Optional<Otp> findByEmail(String Email);

	
	

}
