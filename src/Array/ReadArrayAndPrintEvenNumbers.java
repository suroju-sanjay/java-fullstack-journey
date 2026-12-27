package Array;

import java.util.Scanner;

public class ReadArrayAndPrintEvenNumbers {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a size");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("enter elements");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
//		System.out.println("even "+a);
//		for(int a:arr) {
//			if(a%2==0) {			
//			}
		System.out.println("even numbers from given array");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(arr[i]);
			}
		}

	}

}
