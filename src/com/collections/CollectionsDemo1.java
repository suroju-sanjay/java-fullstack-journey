package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionsDemo1 {

	public static void main(String[] args) {
// Collection is a raw type.
// References to generic type Collection<E> should be parameterized
		Collection c = new ArrayList<>();
		c.add(10);
		c.add("sanjay");
		c.add(30.55);
		c.add(40.0f);
		c.add(8790870984l);
		System.out.println(c);
		System.out.println("*****************demo 1 completed**************");
		Collection <Integer>d =new ArrayList<>();
		d.add(10);
		d.add(20);
		d.add(20);
		d.add(20);
		d.add(20);
		System.out.println(d);
		System.out.println("*****************demo 2 completed**************");
	}

}
