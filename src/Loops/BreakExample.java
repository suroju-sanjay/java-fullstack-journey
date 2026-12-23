package Loops;

public class BreakExample {

	public static void main(String[] args) {
		System.out.println("main method started");
		for(int i=0;i<=10;i++) {
			if(i==5) {
//			break;	//break after get 5
				continue;// continue without 5
			}
				System.out.println(i);
		}
		System.out.println("main method ended");
	}
}
