package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class collectionsDemo4 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("sanjay");
		boys.add("sharath");
		boys.add("bunny");
		boys.add("naveen");
		boys.add("harish");
		boys.add("tharun");
		boys.add("suresh");
		boys.add("sriman");
		System.out.println(boys);
		System.out.println("*************************");
// for each loop
		for (String b : boys) {
			System.out.println(b);
			System.out.println("*************for loop completed************");

		}
		Iterator<String> itr = boys.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			System.out.println("*******iterator method ********");
		}
	}

}
