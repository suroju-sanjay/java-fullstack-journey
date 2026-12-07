package com.Bankingapplicationsusingcustomexception;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws LowCibilException {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter applicant name");
		String name = sc.nextLine();
		System.out.println("enter monthly income");
		double income = sc.nextDouble();
		System.out.println("enter cibil score");
		int cibil = sc.nextInt();
		LoanApplication obj = new LoanApplication(name, income, cibil);
		try {
			obj.checkeligibility();
		} catch (LoanEligibilityException e) {
			System.out.println(e.getMessage());
		} catch (LowCibilException f) {
			System.out.println(f.getMessage());
		}
		sc.close();
	}

}
