package Loops;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {

		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to find factorial");
		int n=sc.nextInt();
		int fact=findfact(n);
		System.out.println("factorial of given number :"+fact);
		System.out.println("main method ended");

	}

	static int findfact (int n) {
		int fact=1;
		for(int i=n;i>=1;i--) {
			fact=fact*i;
		}
	return fact;
	}

}
