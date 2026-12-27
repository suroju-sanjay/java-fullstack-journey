package Array;

public class SearchNamesByCharacter {
//write a program to print names usomg array...?
	public static void main(String[] args) {
	String[]names =new String[5];// 0 1 2 3 4 
	System.out.println(names);
	names[0]="sanjay";
	names[1]="sharath";
	names[2]="bunny";
	names[3]="harish";
	names[4]="naveen";
	for(int i=0;i<names.length;i++) {
		System.out.println(names[i]);
		
	}System.out.println("*********************");
	for(String name:names) {
		if(name.contains("s")) {
			System.out.println(name);
		}
		
	}
		
	}

}
