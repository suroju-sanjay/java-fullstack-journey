package ArrayList;

import java.util.ArrayList;

public class LargestElement {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(50);
		list.add(30);
		list.add(40);
		list.add(90);
		list.add(100);
		int largest=list.get(0);
		for(int i=1;i<list.size();i++) {
		if(list.get(i)>largest) {
			largest=list.get(i);
		}
		
	}
System.out.println("array list "+list);
System.out.println("largest element in array :" +largest);

}
}