package com.corejava;

public class LibraryBook {
	int Bookid;
	String Bookname;
	String Authorname;
	int AvailableCopies;
	static String LibraryName="vcube";

	public void DisplayBookDetails() {
		System.out.println("************LibraryBook details***********");
		System.out.println("Bookid :" + Bookid);
		System.out.println("Bookname :" + Bookname);
		System.out.println("Authorname :" + Authorname);
		System.out.println("AvailableCopies :" + AvailableCopies);
		System.out.println("Libraryname :" + LibraryName);

	}
public void changelibrarydetails() {
	System.out.println("************LibraryBook details***********");
	System.out.println("Bookid :" + Bookid);
	System.out.println("Bookname :" + Bookname);
	System.out.println("Authorname :" + Authorname);
	System.out.println("AvailableCopies :" + AvailableCopies);
	System.out.println("Libraryname :" + LibraryName);
}
	public static void main(String[] args) {
		LibraryBook b1 = new LibraryBook();
		b1.Bookid = 101;
		b1.Bookname = "java";
		b1.Authorname = "srikanth";
		b1.AvailableCopies = 20;
		b1.DisplayBookDetails();
		LibraryBook b2 = new LibraryBook();
		b2.Bookid = 202;
		b2.Bookname = "MySql";
		b2.Authorname = "vishwanath";
		b2.AvailableCopies = 30;
		b2.DisplayBookDetails();
		LibraryBook b3 = new LibraryBook();
		b3.Bookid = 303;
		b3.Bookname = "spring";
		b3.Authorname = "Tharun";
		b3.AvailableCopies = 40;
		b3.DisplayBookDetails();
		LibraryBook b4 = new LibraryBook();
		b4.Bookid = 404;
		b4.Bookname = "oracle";
		b4.Authorname = "prashanth";
		b4.AvailableCopies = 50;
		b4.LibraryName = "slns";
		b4.changelibrarydetails();
	}

}
