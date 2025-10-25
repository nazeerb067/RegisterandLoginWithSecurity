package com.nazeer.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nazeer.springboot.Model.Login;
import com.nazeer.springboot.Model.Register;

public interface LoginRepository  extends JpaRepository<Login, Long>{
	
	Register findByEmail(String email);

}
