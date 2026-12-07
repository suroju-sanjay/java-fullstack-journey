package com.corejava;

public class EmployeeDetails {
static String Departmentname;
static String Location;
int Emp_id;
String Name;
int Mobile;
String Email;


	public static void main(String[] args) {
		Departmentname="jfs";
		Location="kphb";
		EmployeeDetails s1=new EmployeeDetails();
		s1.Emp_id=101;
		s1.Name="sanjay";
		s1.Mobile=8790;
		System.out.println("collegename:-"+Departmentname);
		System.out.println("Location:-"+Location);
		System.out.println("emp_id:-"+s1.Emp_id);
		System.out.println("Name:-"+s1.Name);
		System.out.println("mobile:-"+s1.Mobile);
		

	}

}
