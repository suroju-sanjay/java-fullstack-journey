package methods;

public class Person {

	public static void main(String[] args) {
		System.out.println("main methid started");
		Person p = new Person();
		// call by value
		p.getPersonName("karun");// arguments
		p.getage(21);
		p.getheight(5.5f);

		System.out.println("main method ended");

	}

	void getheight(float height) {
		System.out.println("height of the person : " + height);
	}

	void getage(int age) {
		System.out.println("age of the person : " + age);
	}

	void getPersonName(String name) {
		System.out.println("name of the person : " + name);
	}

}
