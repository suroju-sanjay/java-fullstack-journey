package starpatterns;

public class NumericTriangle2 {

	public static void main(String[] args) {

		System.out.println("main method started");
		for (int i = 0; i <= 6; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();

		}
		System.out.println("main method ended");
	}
}
