package logicalstatements;

import java.util.Scanner;

public class LoanEligibility {

	public static void main(String[] args) {

		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your salary");
		double salary = sc.nextDouble();
		if (salary > 600000.00) {
			System.out.println("you are eligible for personal loan");
		} else {
			System.out.println("concentrate on your career");
		}
	}
}