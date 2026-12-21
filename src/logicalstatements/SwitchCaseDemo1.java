package logicalstatements;

import java.util.Scanner;

public class SwitchCaseDemo1 {

	public static void main(String[] args) {

		System.out.println("main metghod started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter day number 1-7");
		int day=sc.nextInt();
		switch (day) {
		case 1:
			System.out.println("its MONDAY");
			break;
		case 2:
			System.out.println("its TUESDAY");
			break;
		case 3:
			System.out.println("its WEDNESDAY");
			break;
		case 4:
			System.out.println("its THURSDAY");
			break;
		case 5:
			System.out.println("its FRIDAY");
			break;
		case 6:
			System.out.println("its SATAURDAY");
			break;
		case 7:
			System.out.println("its SUNNDAY");
			break;
		default:
			System.out.println("must enter 1 to 7 only");
		}
		
		System.out.println("main method ended");
	}

}
