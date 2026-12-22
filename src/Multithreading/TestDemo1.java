package Multithreading;

import com.corejava.override;
///Java does not support multiple Inheritance, 
///If we extends Thread class, we will be missing one of the concept of oops.
///Which is Inheritance 

public class TestDemo1 extends Thread {

	public static void main(String[] args) {

		System.out.println("main method started");
		TestDemo1 td1 = new TestDemo1();
		td1.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main" + i);
		}

		System.out.println("main method ended");
	}

	@override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("run " + i);
		}
	}
}