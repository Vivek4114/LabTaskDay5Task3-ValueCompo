package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("ec")
public class EmiCalculator {
	@Autowired
	LoanDetails details;
	
	public double calculateBill() {

	    double P = details.loanAmount;
	    double r = details.annualInterestRate / (12 * 100); // monthly interest rate
	    int n = details.tenureInMonths;

	    double amt1 = P * r * Math.pow(1 + r, n);
	    double amt2 = Math.pow(1 + r, n) - 1;

	    double emi = amt1 / amt2;
	    return emi;
	}

	 

}
