package Loops;

import java.util.Scanner;
//WAP to print sum of the digits from Given number..?
//input : 4567
//output : 22

public class SumOfDigits {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		System.out.println("sum of digits :" + sumofdigits(n));
		System.out.println("main method ended");
		sc.close();

	}
//	ex:input:123  >>>> output:6

//	10)123(12
//	   120
//	 -------
//	    3 
//	*************
//	10)12(1
//	   10
//	--------
//	    2    
//	************
//	10)1(0
//	    0
//	________
//	    0
	static int sumofdigits(int n) {
		int count = 0;
		int sum = 0;
		int r = 0;// for reminder
		while (n > 0) {
			r = n % 10;// 123%10=r=3
			n = n / 10;// 123>>we get 123%10=3
			sum = sum + r;

			count++;

		}

		System.out.println("number of digits :" + count);
		return sum;
	}

}
