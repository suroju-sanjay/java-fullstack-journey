package com.corejava;

public class Account {
	static int count = 3653;
	String name;
	int account_number;
	int balance;
	String account_status;

	void display() {
		count++;
		System.out.println("***************account details*****************");
		System.out.println("account holder name:" + name);
		System.out.println("account number     :" + count);
		System.out.println("balance            :" + balance);
		System.out.println("account status     :" + account_status);

	}

	public static void main(String[] args) {

		Account a1 = new Account();
		a1.name = "shiva";
		a1.balance = 50000;
		a1.account_status = "active";
		a1.display();

		Account a2 = new Account();
		a2.name = "ram";
		a2.balance = 70000;
		a2.account_status = "active";
		a2.display();

		Account a3 = new Account();
		a3.name = "vishnu";
		a3.balance = 90000;
		a3.account_status = "IN ACTIVE";
		a3.display();

	}

}
