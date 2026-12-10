package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class MissingNumbers {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(1);
		al.add(3);
		al.add(5);
		al.add(7);
		al.add(8);
		al.add(9);
		al.add(20);
		System.out.println(al);
		System.out.println("missing numbers in array list");
		int min = Collections.min(al);
		int max = Collections.max(al);

		for (int i = min; i <= max; i++) {
			if (!al.contains(i)) {
				
			}
			System.out.println(i);
			
		}
	}

}
