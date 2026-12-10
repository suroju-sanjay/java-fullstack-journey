package methods;

public class Student {

	public static void main(String[] args) {

		System.out.println("main method started");
		Student s1 = new Student();
		s1.read();
		s1.write();
		s1.listen();
		s1.getstudentname();
		System.out.println("maoin method ended");
	}

	void listen() {

		System.out.println("listen method called");
	}

	void write() {
		System.out.println("write method called");
	}

	void read() {
		System.out.println("read method called");
	}

	void getstudentname() {
		System.out.println("student name is"+"sanjay");
	}

}
