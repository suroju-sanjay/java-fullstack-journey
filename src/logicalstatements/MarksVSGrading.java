package logicalstatements;

import java.util.Scanner;

public class MarksVSGrading {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("enter your marks");
		double marks=sc.nextDouble();
//		if(marks>100 || marks<0) {
//			System.out.println("invalid marks");
			
//		}else if(marks>=90) {
//			System.out.println("GRADE A");
//		}else if(marks>=80) {
//			System.out.println("GRADE B");
//		}else if(marks>=70) {
//			System.out.println("GRADE C");
//		}else if(marks>=60) {
//			System.out.println("GRADE D");
//		}else if(marks>=35) {
//		System.out.println("JUST PASSED");
//		}else {
//			System.out.println("FAILED");
//		}
			//same logic we can write with & operation
        if (marks > 100 | marks < 0) {
            System.out.println("Invalid marks");

        } else if (marks >= 90 & marks <= 100) {
            System.out.println("GRADE A");

        } else if (marks >= 80 & marks < 90) {
            System.out.println("GRADE B");

        } else if (marks >= 70 & marks < 80) {
            System.out.println("GRADE C");

        } else if (marks >= 60 & marks < 70) {
            System.out.println("GRADE D");

        } else if (marks >= 35 & marks < 60) {
            System.out.println("JUST PASSED");

        } else {
            System.out.println("FAILED");
        }

        sc.close();
    }
	}


