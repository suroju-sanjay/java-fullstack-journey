package com.corejava;

class GarbageDemo {
	GarbageDemo() {
		System.out.println("object created");

	}

	protected void finalize() {
		System.out.println("garbage collecter collected this object");
	}

	public static void main(String[] args) {
		GarbageDemo obj1 = new GarbageDemo();
		GarbageDemo obj2 = new GarbageDemo();
		System.gc();
		System.out.println("main method ended");

	}

}
