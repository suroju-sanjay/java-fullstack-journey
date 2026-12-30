package starpatterns;

public class RightAlignedTriangle {

	public static void main(String[] args) {

		System.out.println("main method started");

//		for loop for spaces
		for (int i = 1; i <= 6; i++) {
			for (int j = 6; j > i; j--) {
				System.out.print(" ");
			}

//		for loop for stars
			for (int k = 1; k <= i; k++) {
				System.out.print("*");
//				System.out.print(" *");   //for pyramid

			}
			System.out.println();

		}

		System.out.println("main method ended");

	}

}
