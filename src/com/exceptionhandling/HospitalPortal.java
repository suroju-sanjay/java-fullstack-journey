package com.exceptionhandling;

import java.util.Scanner;

//custom exception 1
 class InvalidPatientIdException extends Exception{
	public  InvalidPatientIdException (String message) {
	super(message);
}
 }

 //custom exception 2
 class InvalidReasonException extends Exception{
		public  InvalidReasonException (String message) {
		super(message);
	}
	 }
 
 //custom exception 3
 class InvalidAmountException extends Exception{
		public  InvalidAmountException (String message) {
		super(message);
	}
	 }
 
 
public class HospitalPortal {
	

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter patient id");
			String patientid=sc.nextLine();
			
			System.out.println("enter reason for sickness");
			String reason=sc.nextLine();
			
			
			System.out.println("enter amount to pay");
			double amount =sc.nextDouble();
			
			
			//check patient id
			if(patientid.isEmpty()) {
				throw new InvalidPatientIdException("patient id is missing");
			}if(reason.isEmpty()) {
				throw new InvalidReasonException("reason for sickness is missing");
			}if(amount<=0) {
				throw new InvalidAmountException("please enter valid amount");
			}
			System.out.println("\n hospital posrtal");
			System.out.println("patient id:"+patientid);
			System.out.println("reason"+reason);
			System.out.println("amount"+amount);
		}catch(InvalidAmountException a) {
			System.out.println(a.getMessage());
		}catch(InvalidReasonException b) {
			System.out.println(b.getMessage());
		}catch(InvalidPatientIdException c) {
			System.out.println(c.getMessage());
		}
		

	}

}
