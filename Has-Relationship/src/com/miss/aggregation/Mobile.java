package com.miss.aggregation;

public class Mobile {
String brand;
int ram;
double price;
Sim sim;

public Mobile(String brand,int ram,double price) {
	this.brand=brand;
	this.ram=ram;
	this.price=price;
}
public void displayMobile() {
	System.out.println("Mobile brand  :"+this.brand);
	System.out.println("Mobile ram    :"+this.ram);
	System.out.println("Mobile price  :"+this.price);
}
public void insertSim(Sim sim) {
	this.sim=sim;
	System.out.println("Sim is inserted...");
	
}
}