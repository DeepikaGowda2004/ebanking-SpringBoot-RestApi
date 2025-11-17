package com.example.demo.service;


import org.springframework.http.ResponseEntity;

import com.example.demo.dto.ResponseDto;

public interface AdminService {

	ResponseEntity<ResponseDto> getPendingAccounts();

	ResponseEntity<ResponseDto> getUser(Long accountNumber);

	ResponseEntity<ResponseDto> approveBankAccount(Long accountNumber);

}