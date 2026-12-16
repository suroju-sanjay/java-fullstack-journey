package Constructors;

public class Student {
	int rollno;
	String name;
	int age;

	public Student() {
		System.out.println("no arg cunstroctor called");
		rollno = 100;
		name = "unknown";
		age = 18;
	}

	Student(int rollno, String name, int age) {
		System.out.println("parameterized cunstroctor called");
		
		this.rollno=rollno;
		this.name=name;
		this.age=age;
	}

//	Student(int rn, String nm, int ag) {
//		System.out.println("parameterized cunstroctor called");
////is it also working like parameterized cunstructor instead of using this keyword
//		rollno = rn;
//		name = nm;
//		age = ag;
//	}

	public static void main(String[] args) {

		System.out.println("main method started");
		Student s1 = new Student();
		s1.rollno = 101;
		s1.name = "sanjay";
		s1.age = 22;
		s1.studentinfo();
//		by using parameterized cunstructor

		Student s2 = new Student(102, "shiva", 25);
		s2.studentinfo();
//		by using parameterized cunstructor
		Student s3 = new Student(103, "surya", 23);
		s3.studentinfo();
	}

	void studentinfo() {
		System.out.println("roll no >> " + rollno);
		System.out.println("name of the student >> " + name);
		System.out.println("age of the student >> " + age);
		System.out.println("*********************************");
	}

}
