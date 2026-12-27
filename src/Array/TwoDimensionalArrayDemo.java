package Array;

public class TwoDimensionalArrayDemo {

	public static void main(String[] args) {
		int[][] arr = new int[3][4];// rows&columns>>>>rows-0 1 2 ,columns -0 1 2 3
//		00 01 02 03
//		10 11 12 13
//		20 21 22 23
		arr[0][0] = 100;
		arr[0][1] = 154;
		arr[0][2] = 147;
		arr[0][3] = 234;

		arr[1][0] = 456;
		arr[1][1] = 457;
		arr[1][2] = 213;
		arr[1][3] = 679;

		arr[2][0] = 111;
		arr[2][1] = 153;
		arr[2][2] = 167;
		arr[2][3] = 197;
//		System.out.println(arr[2].length);
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
//		for(int[]a1:arr) {//converting 1 dimensional array from 2dimensional array
//			for(int a:a1) {//1 dimensional array converting into normal value
////				System.out.println(a);//print like list	
//				System.out.print(a+" ");//single line
//			}
//			System.out.println();
//		}

	}

}
