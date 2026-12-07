package com.corejava;

public class product {
int productId;
String productName;
int productPrice;
String productInfo;
static String companyName="sansai";

{
	System.out.println("company name : " +companyName);
}

void show() {
	System.out.println("productID : "+productId);
System.out.println("productname:"+productName);
System.out.println("productPrice:"+productPrice);
System.out.println("productinfo:"+productInfo);

}
	public static void main(String[] args) {
		product obj1 = new product();
		obj1.productId=101;
		obj1.productInfo="hp";
		obj1.productName="laptop";
		obj1.productPrice=20000;
		obj1.show();
	
	       

	}

}
