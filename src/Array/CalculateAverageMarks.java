package Array;

public class CalculateAverageMarks {
//wap to print sum and avg of student marks
	public static void main(String[] args) {
		int[]marks= {99,98,97,96,95,94};
		int sum=0;
		int avg=0;
//		for(int m:marks) {
//			sum=sum+m;//99+98+97+96+95+94=579
//		}
//		avg=sum/marks.length;
//		another way
		for(int i=0;i<marks.length;i++) {
			sum=sum+marks[i];
		}
		avg=sum/marks.length;
		
		System.out.println("sum of marks :"+sum);
		System.out.println("avg of marks :"+avg);
		
		
		
	}

}
