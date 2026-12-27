package com.abc.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.web.SavingsRateService;
import com.abc.web.model.SavingsRateModel;

@RestController
@RequestMapping("/api/savings")
public class SavingsRatesController {
	
	@Autowired
	private SavingsRateService savingsRateService;
	
	@GetMapping("/rates")
	public ResponseEntity<?> getSavingsRates(){
		List<SavingsRateModel> rates = savingsRateService.getSavingsRates();
		return ResponseEntity.ok(rates);
	}

}
