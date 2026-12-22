package Loops;

import java.util.Scanner;

public class FactorialRecurssion {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("enter a number to find factorial");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int fact = findfact(n);

		System.out.println("factorial of given number :" + fact);
		System.out.println("main method ended");

	}

	static int findfact(int n) {
		if (n == 0 || n == 1) {
			return 1;
		}

//		5*findfact(4)5*24=120
//		4*findfact(3)4*6=24
//		5*findfact(2)3*2=6
//		5*findfact(1)2*1=2
		return n * findfact(n - 1);
	}
}
