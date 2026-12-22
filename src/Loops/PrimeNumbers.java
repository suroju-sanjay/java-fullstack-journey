package Loops;

import java.util.Scanner;

public class PrimeNumbers {
//a whole number greater than 1 that can only be divided evenly by 1
//and itself ex:2 3 5 7 11 13 17 19 23
	static boolean isprime(int n) {
		boolean status=true;
		if(n ==0 || n ==1) {
			return false;
		}
		for(int i=2;i<n;i++) {
			if(n % i == 0) {
				status =false;
				break;
			}
		}
		
		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("how many prime numbers you want to print ");
		int n = sc.nextInt();
		for (int i = 0; i <= n; i++) {
			if (isprime(i)) {
				System.out.println(i +" ");
//				int count=1;
//				System.out.println(count++);			}
		}
		}
		
		System.out.println("main method ended");
	}

	

	
}
