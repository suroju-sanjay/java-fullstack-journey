package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class MergeLists {

	public static void main(String[] args) {
		ArrayList<Integer> l1=new ArrayList<>();
		l1.add(1);
		l1.add(3);
		l1.add(5);
		ArrayList<Integer> l2=new ArrayList<>();
		l2.add(2);
		l2.add(4);
		l2.add(6);
		ArrayList<Integer> l3=new ArrayList<>();
		l3.addAll(l1);
		l3.addAll(l2);
		Collections.sort(l3);
		System.out.println(l3);
	}

}
