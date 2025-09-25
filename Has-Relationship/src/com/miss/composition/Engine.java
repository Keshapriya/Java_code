package com.miss.composition;

public class Engine {
String type;
int cc;
int noOfCyl;

public Engine(String type,int cc,int noOfCyl) {
	this.type=type;
	this.cc=cc;
	this.noOfCyl=noOfCyl;
}
public void EngineDetails() {
    System.out.println("Engine Type      :"+ this.type);
    System.out.println("Engine cc        :"+ this.cc);
    System.out.println("Engine Cylinders :" +this.noOfCyl);
}
}