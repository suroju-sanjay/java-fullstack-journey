package Array;

public class TwodimensionalArrayStrings {

	public static void main(String[] args) {
		String [][]names=new String[2][3];
		names[0][0]="core";
		names[0][1]="oops";
		names[0][2]="spring";
		
		
		names[1][0]="html";
		names[1][1]="react";
		names[1][2]="css";
		
//		for(String[]n1:names) {
//			for(String n:n1) {
//				System.out.print(n+" ");
//			}
//			System.out.println();
//		}
		
		for(int i=0;i<names.length;i++) {
			for(int j=0;j<names[i].length;j++) {
				System.out.print(names[i][j]+ " ");
			}
			System.out.println();
		}
	}

}
