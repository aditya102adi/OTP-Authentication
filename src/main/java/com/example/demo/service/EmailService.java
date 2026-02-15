package com.example.demo.service;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {
	
	JavaMailSender javaMailSender;
	
	public EmailService(JavaMailSender javaMailSender) {
		this.javaMailSender = javaMailSender;
	}
	
	public void sendOTP(String email, int otp) {
		SimpleMailMessage msg = new SimpleMailMessage();
		msg.setTo(email);
		msg.setText("Your OTP is: " + otp);
		msg.setSubject("LOGIN OTP");
		msg.setFrom("adityaxs.official@gmail.com");
		
		javaMailSender.send(msg);
	}
	
}
