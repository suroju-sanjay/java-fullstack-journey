package logicalstatements;

import java.util.Scanner;

public class ElegebleForVote {

	public static void main(String[] args) {

		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("you are eligible for vote ");
		} 
		else {
			System.out.println("babu pakkak elli aaduko!!!");
			System.out.println("neek inka time undhi");
			
		}
		System.out.println("main method started");
	}
}
//if you have multiple statements you must need {} after if statments
//if you have single statement ou can use without {}also  working
//not mandatory else