package Loops;

import java.util.Scanner;
//WAP to print The number in a Reverse Order ..? 
//input : 567 
//output : 765 

public class NumberInReverseOrder {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int reversenum = reversenumber(n);
		if(n==reversenum) {
			System.out.println("the given num is palindrome");
		}else {
			System.out.println("the given num is not palindrome");

		}
		System.out.println("revrse of given number" + reversenum);

		System.out.println("main method ended");
	}

	static int reversenumber(int n) {
		int rev = 0;
		int r = 0;
		while (n > 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;
		}
		return rev;
	}

}
