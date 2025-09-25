package com.rc.objectclass;

public class Mobile {
String brand;
String color;
double price;

Mobile(String brand,String color,double price){
	this.brand=brand;
	this.color=color;
	this.price=price;
}
public String toString() {
	System.out.println("Brand :"+this.brand);
	System.out.println("Color :"+this.color);
	System.out.println("Price :"+price);
	return "";
	}
public static void main(String[] args) {
	Mobile m1=new Mobile("Xiami","skywhite",12000.00);
	Mobile m2=new Mobile("Oppo","purple",12500.00);
	System.out.println();
	System.out.println(m1);
	System.out.println(m2);
}
}
