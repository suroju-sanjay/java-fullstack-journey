package starpatterns;

public class HalfDiamond2 {

	public static void main(String[] args) {


//		space for upper triangle
		for(int i=1;i<=6;i++) {
			for(int j=6;j>i;j--) {
				System.out.print(" ");
			}
//			stars for upper triangle
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}
			System.out.println();
		}
//		space for lower triangle
		for(int i=5;i>=1;i--) {
			for(int j=1;j<=6-i;j++) {
				System.out.print(" ");
			}
//			stars for lower triangle
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}System.out.println();
		}
		
	}

}
