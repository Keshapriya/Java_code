package com.miss.laptop;

public class Laptop extends Product implements Electronics{
String processor;
Laptop(int id,String brand,String processor){
	super(id,brand);
	this.processor=processor;
}
public void switchon() {
	System.out.println("Laptop is on..");
}
public void switchoff() {
	System.out.println("Laptop is off..");
}
void coding() {
	System.out.println("It is used for coding..");
}
void laptopinfo() {
	System.out.println("\nID is "+id+"\n"+"Brand is "+brand+"\n"+"Processor is "+processor);
}

}
