package com.example.demo.controller;

import java.security.Principal;
import java.util.Map;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ResponseDto;
import com.example.demo.dto.SavingAccountDto;
import com.example.demo.dto.TransferDto;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

	private final UserService userService;

	@GetMapping("/account/bank")
	public ResponseEntity<ResponseDto> viewSavingsAccount(Principal principal) {
		return userService.viewSavingsAccount(principal);
	}

	@PostMapping("/account/bank")
	public ResponseEntity<ResponseDto> createSavingsAccount(Principal principal,
			@RequestBody @Valid SavingAccountDto accountDto) {
		return userService.createSavingsAccount(principal, accountDto);
	}

	@GetMapping("/bank-balance")
	public ResponseEntity<ResponseDto> checkBalance(Principal principal) {
		return userService.checkBalance(principal);
	}

	@PatchMapping("/deposit")
	public ResponseEntity<ResponseDto> intializeDeposit(@RequestBody Map<String, Double> map, Principal principal) {
		return userService.deposit(principal, map);
	}

	@PostMapping("/confirm-deposit")
	public ResponseEntity<ResponseDto> confirmDeposit(@RequestParam Double amount,
			@RequestParam String razorpay_payment_id, Principal principal) {
		return userService.confirmPayment(amount, razorpay_payment_id, principal);
	}

	@PostMapping("/transafer")
	public ResponseEntity<ResponseDto> transferAmount(Principal principal,@RequestBody TransferDto dto) {
		return userService.transfer(principal,dto);
	}
}