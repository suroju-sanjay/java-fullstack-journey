package com.collections;

import java.util.Collection;
import java.util.LinkedList;

public class collectionsDemo3 {

	public static void main(String[] args) {
		Collection<Integer> c1=new LinkedList<>();
		Collection<Integer> c2=new LinkedList<>();
		System.out.println(c1.isEmpty());//	Returns true if this collection contains no elements.
		System.out.println(c1.equals(c2));//true because nothing in both
		System.out.println("*******************************");
		Collection<Integer> d1=new LinkedList<>();
		d1.add(10);
		d1.add(20);
		System.out.println(d1);
		Collection<Integer> d2=new LinkedList<>();
		d2.add(10);
		d2.add(20);
		System.out.println(d2);
		System.out.println(d1.equals(d2));//true
		System.out.println("********************************");
		Collection<Integer> e1=new LinkedList<>();
		e1.add(10);
		e1.add(20);
		System.out.println(e1);
		Collection<Integer> e2=new LinkedList<>();
		e2.add(20);
		e2.add(10);
		System.out.println(e2);

		System.out.println(e1.equals(e2));//false because of hash code
		System.out.println("********************************");
		
		Collection<String> course=new LinkedList<>();
		course.add("java");
		if(course.isEmpty()) {
			course.add("python");
			course.add("datascience");
		}
		System.out.println(course);
	}

}
