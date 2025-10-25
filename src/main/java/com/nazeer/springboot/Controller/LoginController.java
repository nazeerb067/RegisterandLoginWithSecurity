package com.nazeer.springboot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.nazeer.springboot.Model.Register;
import com.nazeer.springboot.Service.LoginService;

import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/api/login")
public class LoginController {
	
	@Autowired
	private LoginService loginService;
	
	@GetMapping("/loginpage")
	public String LoginPage()
	{
		return "login";
	}
	
	@PostMapping("/loginUser")
	public String login(@RequestParam String email, String password, HttpSession session, Model model)
	{
		try
		{
			Register user  = loginService.authenticate(email, password);
			
			session.setAttribute("LoggedUser", user);
			return "redirect:/dashboard";
			 
		
	
		}
		
		catch(Exception ex) {
			model.addAttribute("error", ex.getMessage());
			return "login";
			}
	}
	
	@GetMapping("/dashboard")
	
	public  String dashboard(HttpSession session, Model model)
	{
		Register user = (Register) session.getAttribute("LoggedUser");
		if(user == null)
		{
			return "redirect:/login";
			
		}
		model.addAttribute("user", user);
		return "dashboard";
		
		
	}
	
	
	
	@GetMapping("/logout")
	public String Logout(HttpSession session)
	{
		session.invalidate();
		return "redirect:/login";
	}
	
	
	

}
