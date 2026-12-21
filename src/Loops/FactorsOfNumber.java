package Loops;

import java.util.Scanner;

public class FactorsOfNumber {
	// wap to print factors/divisiors of given number
	//input:6
	//output:1,2,3,6
	void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		factor(n);
		System.out.println("main method ended");
		
	}
	static void factor(int n) {
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.println(i);
			}
		}
	}
//	exclude given number
//	static void factor(int n) {
//		for(int i=1;i<=n/2;i++) {
//			if(n%i==0) {
//				System.out.println(i);
//			}
//		}
//	}

}
