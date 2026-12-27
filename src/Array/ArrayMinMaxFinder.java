package Array;

public class ArrayMinMaxFinder {
//wap to find min&max in array
	public static void main(String[] args) {
		System.out.println("main method started");
		int[] numbers = { 7, 18, 19, 6, 5, 10, 55, 65, 75 };
		int min = numbers[0];
		int max = numbers[0];
		for (int a : numbers) {
			if (a < min) {
				min = a;
			} else if (a > max) {
				max = a;
			}
		}

		System.out.println("min value is :" + min);
		System.out.println("max value is :" + max);
		System.out.println("main method ended");
	}

}
