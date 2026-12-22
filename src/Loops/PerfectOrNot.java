package Loops;

import java.util.Scanner;

public class PerfectOrNot {

	public static void main(String[] args) {
//A perfect number is a positive integer equal to the sum of its proper
//divisors (all positive divisors except the number itself).
//The smallest example is 6,
//	since its proper divisors are 1, 2, and 3, and 1 + 2 + 3 = 6.

		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("eneter a number");
		int n = sc.nextInt();
		boolean status = isperfect(n);
		if (status) {
			System.out.println("the given number is perfect");
		} else {
			System.out.println("the given number is not perfect");
		}
	}

	static boolean isperfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}

}
