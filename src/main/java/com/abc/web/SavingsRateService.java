package com.abc.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.abc.web.model.SavingsRateModel;

@Service
public class SavingsRateService {
	
	public List<SavingsRateModel> getSavingsRates() {
		List<SavingsRateModel> rates = new ArrayList<SavingsRateModel>();
		
		SavingsRateModel rate1 = new SavingsRateModel();
		rate1.setRateName("Easy Access Savings");
		rate1.setRateValue(1.5);
		rate1.setLastDate("31-12-2026");
		
		SavingsRateModel rate2 = new SavingsRateModel();
		rate2.setRateName("Regular Savings");
		rate2.setRateValue(3.0);
		rate2.setLastDate("31-12-2026");
		
		SavingsRateModel rate3 = new SavingsRateModel();
		rate3.setRateName("Fixed Term Deposits");
		rate3.setRateValue(2.5);
		rate3.setLastDate("31-12-2026");
		
		rates.add(rate1);
		rates.add(rate2);
		rates.add(rate3);
		
		return rates;
	}

}
