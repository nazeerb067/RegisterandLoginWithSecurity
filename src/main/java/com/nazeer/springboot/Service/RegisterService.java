package com.nazeer.springboot.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nazeer.springboot.Dto.OtpDto;
import com.nazeer.springboot.Exception.EmailAlreadyExistsException;
import com.nazeer.springboot.Exception.PasswordMismatchException;
import com.nazeer.springboot.Exception.UserAlreadyExistsException;
import com.nazeer.springboot.Model.Otp;
import com.nazeer.springboot.Model.Register;
import com.nazeer.springboot.Repository.OtpRepository;
import com.nazeer.springboot.Repository.RegisterRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class RegisterService {

    @Autowired
    private RegisterRepository registerRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Register RegisterForm(Register register, HttpServletRequest request) {

        // Validation
        if (registerRepository.existsByEmail(register.getEmail())) {
            throw new EmailAlreadyExistsException("This Email already exists");
        }
        if (registerRepository.existsByUsername(register.getUsername())) {
            throw new UserAlreadyExistsException("This user already exists");
        }
        if (!register.getPassword().equals(register.getConfirmPassword())) {
            throw new PasswordMismatchException("Passwords do not match");
        }

        // Create new user object to save
        Register form = new Register();
        form.setFullName(register.getFullName());
        form.setUsername(register.getUsername());
        form.setEmail(register.getEmail());
        form.setPhoneNumber(register.getPhoneNumber());
        form.setAddress(register.getAddress());
        form.setRole(register.getRole()); 

        // ✅ Encrypt password
        String encodedPassword = passwordEncoder.encode(register.getPassword());
        form.setPassword(encodedPassword);

        // Do not save confirm password
        form.setConfirmPassword(null);

        // Save encrypted password
        Register savedUser = registerRepository.save(form);

        // Send OTP
        Otp otp = new Otp();
        otp.setEmail(savedUser.getEmail());
        otp.setOtp(generateOtp());
        otp.setGeneratedAt(LocalDateTime.now());
        otpRepository.save(otp);

        sendOtpToMail(savedUser.getEmail(), otp);

        return savedUser;
    }
    

    private String generateOtp() {
        return String.valueOf((int) (Math.random() * 900000) + 100000); // 6-digit OTP
    }
    

    private void sendOtpToMail(String email, Otp otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP for registration");
        message.setText("Dear User,\n\nYour OTP is: " + otp.getOtp() + "\nIt is valid for 3 minutes.\n\nThank you.");
        mailSender.send(message);
    }

    public void verifyOtp(OtpDto dto) throws Exception {
        Otp otp = otpRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new Exception("No OTP found"));

        if (!otp.getOtp().equals(dto.getOtp())) {
            throw new Exception("Invalid OTP");
        }
        if (otp.getGeneratedAt().plusMinutes(3).isBefore(LocalDateTime.now())) {
            throw new Exception("OTP is expired");
        }

        Register user = registerRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new Exception("User not found"));
        user.setOtpVerified(true);
        registerRepository.save(user);
    }

    public void resendOtp(String email) throws Exception {
        Register register = registerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        Otp otp = otpRepository.findByEmail(email).orElse(new Otp());

        otp.setEmail(email);
        otp.setOtp(generateOtp());
        otp.setGeneratedAt(LocalDateTime.now());
        otp.setOtpVerified(false);

        otpRepository.save(otp);
        sendOtpToMail(email, otp);
    }
}
