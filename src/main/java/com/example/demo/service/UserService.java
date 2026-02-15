package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginReq;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.AppUser;
import com.example.demo.repositry.UserRepositry;

@Service
public class UserService {

    private EmailService emailService;
	private UserRepositry userRepositry;
	
	//Store the User Email -> OTP
	private Map<String, Integer> map = new HashMap();
	
	public UserService(UserRepositry userRepositry, EmailService emailService) {
		this.userRepositry = userRepositry;
		this.emailService = emailService;
	}
	
	public String register(RegisterRequest loginRequest) {
		
		AppUser user = new AppUser();
		user.setName(loginRequest.getName());
		user.setAge(loginRequest.getAge());
		user.setEmail(loginRequest.getEmail());
		user.setPassword(loginRequest.getPassword());
		user.setPhone(loginRequest.getPhone());
		
		userRepositry.save(user);
		
		return "Sucess";
	}
	
	public String login(LoginReq loginReq) {
		
		AppUser appUser = userRepositry.findByName(loginReq.getName()).orElse(null);
		if(appUser == null)
			return "Wrong";
		
		
		System.out.println(appUser.getName() + " " + appUser.getPassword() + " " + appUser.getEmail());
		if(!appUser.getPassword().equals(loginReq.getPassword()) || !appUser.getEmail().equals(loginReq.getEmail())) {
			return "Wrong";
		}
		
		sendOTP(appUser);
		return "OTP_SEND";
	}
	
	public void sendOTP(AppUser appUser) {
		int otp = getOTP();
		map.put(appUser.getEmail(), otp);
		emailService.sendOTP(appUser.getEmail(), otp);
		System.out.println("OTP SEND" + otp);
	}
	
	public int getOTP() {
		return new Random().nextInt(100000,999999);
	}
	
	
	public String verify_OTP(String email, int otp) {
		if(map.get(email) != null && map.get(email) == otp) {
			return "success";
		}
		return "login";
	}
}
