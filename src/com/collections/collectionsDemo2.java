package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class collectionsDemo2 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("sanjay");
		boys.add("sharath");
		boys.add("bunny");
		boys.add("naveen");
		boys.add("harish");
		boys.add(null);
		boys.add(null);
		boys.add(null);
		Collection<String> girls = new ArrayList<>();
		girls.add("siri");
		girls.add("vennela");
		girls.add("chanvika");
		girls.add("harinika");
		girls.add("harshitha");
		girls.add(null);
		girls.add(null);
		girls.add(null);
		Collection<String> kids = new ArrayList<>();
		kids.add(null);
		System.out.println(boys);
		System.out.println(girls);
		System.out.println("***********************************************");
		Collection<String> students=new ArrayList<>();
//Adds all of the elements in the specified collection to this collection (optional operation).
		students.addAll(boys);
		students.addAll(girls);
		System.out.println(students);
		System.out.println("$$$$$$$$$$$$$$$$$$$$$$");
//clear method Removes all of the elements from this collection (optional operation).
		boys.clear();
		System.out.println(students);
		System.out.println("i clear all the boys after adding boys into student list");
		System.out.println(boys);
//contains method Returns true if this collection contains the specified element.
		System.out.println(students.contains("surya"));//false
		System.out.println(students.contains("sanjay"));//true
		System.out.println("Sanjay");//false
//contains method is checking smaller case and uppercase letters also
//Returns true if this collection contains all of the elements in the specified collection.
		System.out.println(students.containsAll(boys));//true
		System.out.println(students.containsAll(kids));//true because nothing in kids 
		kids.add("hanvika");
		System.out.println(kids);
		System.out.println(students.containsAll(kids));//false
		
	}
}
