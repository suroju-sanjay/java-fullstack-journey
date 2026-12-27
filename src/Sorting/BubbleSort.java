package Sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int count1 = 0;
		int count2 = 0;

		int[] arr = { 6, 5, 4, 3, };
		int temp = 0;
//		Arrays.sort(arr);
		System.out.println("before sorting");
		System.out.println(Arrays.toString(arr));
		for (int i = 0; i < arr.length - 1; i++) {

			count1++;
			boolean isSwapped = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					isSwapped = true;
				}
				count2++;

			}
			if (!isSwapped) {
				break;
			}

		}
		System.out.println("conunt1 :" + count1);
		System.out.println("conunt2 :" + count2);

		System.out.println("after sorting");
		System.out.println(Arrays.toString(arr));

	}
}
