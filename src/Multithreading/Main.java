
package Multithreading;

class Mytask implements Runnable {

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			System.out.println("run " + i);
		}
	}
}

public class Main {

	public static void main(String[] args) {

		Mytask task = new Mytask();

		Thread t3 = new Thread(task);
		
		t3.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main " + i);
		}
	}
}