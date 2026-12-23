package Loops;

import java.util.Scanner;

//Q) WAP to print the Given number is Armstrong or not ..?  

//An Armstrong number (also called a narcissistic number) is a number 
//that equals the sum of its own digits 
//each raised to the power of the total number of digits.
//—for example, 153 = 1³ + 5³ + 3³.
//Armstrong Number : 
//ex: 153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153 
//ex: 370 = 3 ^3 + 7^3 + 0 = 27 + 343 = 370 
//ex: 371 = 3 ^3 + 7^3 + 1 = 27 + 343 + 1= 371
//ex: 1 = 1 to 9 
public class ArmstrongOrNot {

	public static void main(String[] args) {
		System.out.println("main method started");
//		System.out.println(Math.pow(3,4 ));
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to check armstrong or not");
		int n =sc.nextInt();
		
		boolean status=isArmstrong(n);
		if(status) {
			System.out.println("the given number is armstrong");
		}else {
			System.out.println("the given number is not armstrong");
		}
		
		System.out.println("main method started");

	}

	static boolean isArmstrong(int n) {
		boolean status=false;
		int r=0;
		int sump=0;
		int temp=n;
		int count=0;
		int n1=n;
		
		while(n1>0) {
			n1=n1/10;
			count++;
		}
		while(n>0) {
			r=n%10;//153%10=3
			n=n/10;//153/10=15
			sump=(int)(sump+Math.pow(r,count));
//			sump=sump+r*r*r;	
			
		}
		if(sump==temp) {
			status=true;
		}
		
		return status;
		
	}

}
