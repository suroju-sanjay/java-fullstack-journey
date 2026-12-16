package Constructors;

public class Customers {
	int cid;
	String cname;

// no arg cunstroctor
	Customers() {
		System.out.println("no arg cunstroctor called");
		cid = 100;
		cname = "unknown";
	}

	public static void main(String[] args) {

		System.out.println("main method started");
		Customers c = new Customers();
		c.show();

		Customers c1 = new Customers();
		c1.show();

	}

	void show() {
		System.out.println("customer id : " + cid);
		System.out.println("customer name " + cname);

	}
}