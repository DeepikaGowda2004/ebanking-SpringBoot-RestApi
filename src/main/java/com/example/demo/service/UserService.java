package com.example.demo.service;


import java.security.Principal;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.OtpDto;
import com.example.demo.dto.ResetPasswordDto;
import com.example.demo.dto.ResponseDto;
import com.example.demo.dto.SavingAccountDto;
import com.example.demo.dto.UserDto;

public interface UserService {

	ResponseEntity<ResponseDto> register(UserDto dto);

	ResponseEntity<ResponseDto> verifyOtp(OtpDto dto);

	ResponseEntity<ResponseDto> resendOtp(String email);

	ResponseEntity<ResponseDto> forgotPassword(String email);

	ResponseEntity<ResponseDto> resetPassword(ResetPasswordDto dto);

	ResponseEntity<ResponseDto> login(LoginDto dto);

	ResponseEntity<ResponseDto> viewSavingsAccount(Principal principal);

	ResponseEntity<ResponseDto> createSavingsAccount(Principal principal, SavingAccountDto accountDto);

}