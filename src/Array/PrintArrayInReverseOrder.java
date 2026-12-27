package Array;

public class PrintArrayInReverseOrder {

	public static void main(String[] args) {

//		int[]arr= {};
//		System.out.println(arr);//address of the array
//		int max range[214783648]
		int[] arr = { 10, 20, 30, 40, 50, 60 };
		System.out.println(arr);
		System.out.println("*****************");
		System.out.println("correct order");
		for (int i = 0; i < arr.length; i++) {

			System.out.println(arr[i]);
		}
		System.out.println("revrse order");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i]);
		}
	}

}
