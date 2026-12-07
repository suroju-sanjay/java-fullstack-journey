package com.Bankingapplicationsusingcustomexception;

public class LoanApplication {
	String applicantName;
	double monthlyIncome;
	int cibil;
	public LoanApplication(String applicantName, double monthlyIncome, int cibil) {
		super();
		this.applicantName = applicantName;
		this.monthlyIncome = monthlyIncome;
		this.cibil = cibil;
	}
	public void checkeligibility()throws LoanEligibilityException,LowCibilException{
		if(monthlyIncome<25000) {
			throw new LoanEligibilityException("applicant is not eligible for loan approval");
			
		}if(cibil<700) {throw new LowCibilException("applicant CIBIL score is low");
	}
System.out.println("loan application successful");
	}
}