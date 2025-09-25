package com.miss.assignment;

public class JobApplication {
String name;
long mob;
String email;
String qual;
int pincode;
String skill;
JobApplication(String name,long mob,String email){
	this.name=name;
	this.mob=mob;
	this.email=email;
}
JobApplication(String name,long mob,String email,String qual,int pincode,String skill){
	this.name=name;
	this.mob=mob;
	this.email=email;
	this.pincode=pincode;
	this.qual=qual;
	this.skill=skill;
}
JobApplication(String name,long mob,String email,String qual,int pincode){
	this.name=name;
	this.mob=mob;
	this.email=email;
	this.pincode=pincode;
	this.qual=qual;
}
JobApplication(String name,long mob,String email,String qual,String skill){
	this.name=name;
	this.mob=mob;
	this.email=email;
	this.qual=qual;
	this.skill=skill;
}
JobApplication(String name,long mob,String email,int pincode){
	this.name=name;
	this.mob=mob;
	this.email=email;
	this.pincode=pincode;
}
JobApplication(String name,long mob,String email,String qual){
	this.name=name;
	this.mob=mob;
	this.email=email;
	this.qual=qual;
}
void display() {
	System.out.println(name);
    System.out.println(mob);
    System.out.println(email);
    System.out.println(qual);
    System.out.println(pincode);
    System.out.println(skill);
}
}
