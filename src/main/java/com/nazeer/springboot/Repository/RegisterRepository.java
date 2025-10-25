package com.nazeer.springboot.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nazeer.springboot.Model.Register;

@Repository
public interface RegisterRepository extends JpaRepository<Register, Long> {

	boolean existsByEmail(String email);

	boolean existsByUsername(String username);

	Optional<Register> findByEmail(String email);
	
	

}
