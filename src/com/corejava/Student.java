package com.corejava;
public class Student {
	static String Collegename;
	static String Location;
	int RollNo;
	String Name;
	int Mobile;
	String Email;
	String Branch;
	public static void main(String[] args) {
		String Collegename = "vcube";
		String location= "kphb";
		Student s1 = new Student();
		s1.RollNo = 71;
		s1.Name = "Sanjay";
		s1.Mobile = 84;
		s1.Email = "sanjayv8790@gmai.com";
		s1.Branch = "cse";
		System.out.println(Collegename);
		System.out.println(location);
		System.out.println(s1.RollNo);
		System.out.println(s1.Name);
		System.out.println(s1.Mobile);
		System.out.println(s1.Email);
	}
}