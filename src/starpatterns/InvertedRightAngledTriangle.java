package starpatterns;

public class InvertedRightAngledTriangle {

	public static void main(String[] args) {

		System.out.println("main method started");
		for (int i = 1; i <= 6; i++) {
			for (int j = 6; j >= i; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
