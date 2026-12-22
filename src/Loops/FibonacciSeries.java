package Loops;

import java.util.Scanner;

public class FibonacciSeries {
//wap to print fibonacci series
//intput:10
//output:0 1 1 2 3 5 8 13 21 34

	public static void main(String[] args) {
		System.out.println("fibonacci series :");
		Scanner sc = new Scanner(System.in);
		System.out.println("how many numbers u want to print");
		int n = sc.nextInt();
		fibonacciseries(n);

	}

	static void fibonacciseries(int n) {
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.print(n1 + " " + n2+ " ");// 0 1
		for (int i = 1; i <= n - 2; i++) {
			n3 = n1 + n2;
			System.out.print(n3 + " ");// 1 2 3 5 8 13
			n1 = n2;
			n2 = n3;
		}
	}

}
