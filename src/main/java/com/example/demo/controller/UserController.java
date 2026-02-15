package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.LoginReq;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.UserService;

@Controller
public class UserController {

	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	

	@RequestMapping("/")
	public String home() {
		return "index";
	}
	
	@GetMapping("/login")
	public String loginPage() {
	    return "login";  
	}
	
	@GetMapping("/index")
	public String registerPage() {
	    return "index";   
	}
	
	@GetMapping("/otp")
	public String optPage() {
	    return "otrp";   
	}
	
	
	@PostMapping("/register")
	public String register(@ModelAttribute RegisterRequest loginRequest) {
		userService.register(loginRequest);
		return "login";
	}
	
	
	@PostMapping("/login")
	public String login(@ModelAttribute LoginReq loginReq, Model m) {
		String message = userService.login(loginReq);
		
		if(message.equals("OTP_SEND")) {
			return "otp";
		}
		
		m.addAttribute("error", "Invalid Credentials");
		return "login";
	}
	
	@PostMapping("/verifyOTP")
	public String otpVerify(@RequestParam String email, @RequestParam int otp, Model m) {
		
		String msg = userService.verify_OTP(email, otp);
		if(msg.equals("success")) {
			return "dashboard";
		}
		
		m.addAttribute("error", "Wrong OTP");
		return "otp";
	}
}
