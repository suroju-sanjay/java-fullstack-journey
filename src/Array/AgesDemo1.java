package Array;

public class AgesDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");

//		step 1:declaration
		int[]ages;
//		step2:creation
		ages = new int[10];//0 1 2 3 4 5 6 7 8 9 
//		step 3:initialization
		ages[0]=21;
		ages[1]=23;
		ages[2]=26;
		ages[3]=19;
		ages[4]=17;
		ages[5]=30;
		ages[6]=32;
		ages[7]=21;
		ages[8]=18;
		ages[9]=16;
//		step 4 :representation
		for(int age:ages) {

			if(age%2==0) {
				System.out.println(age);
				System.out.println("******************");
			}
			
		}
		for(int i=0;i<ages.length;i++) {
			System.out.println(ages[i]);
		}
		
		
		System.out.println("main method ended");

	}

}
