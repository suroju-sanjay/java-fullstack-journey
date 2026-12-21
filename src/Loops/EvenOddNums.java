package Loops;

public class EvenOddNums {

	public static void main(String[] args) {

		System.out.println("main method started");
		// wap to print even numbers
		System.out.println("even numbers");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println(i);
			}
		}
		// wap to print odd numbers
		System.out.println("odd numbers");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 1 && i != 0) {
				System.out.println(i);
			}
		}

		System.out.println("main method ended");

	}

}
