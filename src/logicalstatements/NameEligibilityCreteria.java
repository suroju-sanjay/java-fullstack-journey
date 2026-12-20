package logicalstatements;

import java.util.Scanner;

public class NameEligibilityCreteria {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your full name");

		String fullname = sc.nextLine();
		if (fullname.length() >= 15) {
			System.out.println("name is too long");
			System.out.println("give short name");
		} else {
			System.out.println("MR " + fullname);
			System.out.println("you can add your name to the application");
		}
	}

}
