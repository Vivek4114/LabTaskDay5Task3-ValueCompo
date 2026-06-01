package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;

public class LoanDetails {

	@Value("500000")
	double loanAmount;
	@Value("10")
	double annualInterestRate;
	@Value("60")
	int tenureInMonths;
}
