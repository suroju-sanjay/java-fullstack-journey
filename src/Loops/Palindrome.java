package Loops;

import java.util.Scanner;

public class Palindrome {
//	wap to check given number is palindrome
//	input:123
//	not palindrome
//	input:454
//	palindrome

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		boolean status = ispalindrome(n);
		if (status) {
			System.out.println("given number is palindrome");
		} else {
			System.out.println("given number is not palindrome");
		}

		System.out.println("main method started");

	}

	static boolean ispalindrome(int n) {
		boolean status = false;
		int r = 0;
		int rev = 0;
		int temp = n;
		while (n > 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;
		}
		if (rev == temp) {
			status = true;
		}

		return status;
	}

}
