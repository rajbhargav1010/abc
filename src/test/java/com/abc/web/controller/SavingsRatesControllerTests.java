package com.abc.web.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.abc.web.model.SavingsRateModel;

@SpringBootTest
public class SavingsRatesControllerTests {
	
	@Autowired
	private SavingsRatesController controller ;
	
	
	//@Test
	public void testGetSavingsRates() {
		// Implement test logic for getSavingsRates method
		
		ResponseEntity<?> response = controller.getSavingsRates();
		assertEquals(HttpStatus.OK, response.getStatusCode());	
		
		
		List<SavingsRateModel> rates = (List<SavingsRateModel>) response.getBody();
		assertEquals(3, rates.size());
		assertEquals("Easy Access Savings", rates.get(0).getRateName());
		assertEquals(1.5, rates.get(0).getRateValue());
		assertEquals("31-12-2026", rates.get(0).getLastDate());
		
		
	}
	
}
