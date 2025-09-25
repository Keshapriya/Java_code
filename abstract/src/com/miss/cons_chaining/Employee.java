package com.miss.cons_chaining;

public class Employee extends Person{
int id;
String cname;
double sal;
Employee(int id,String name,String cname,long mobno,String email,double sal){
	super(name,mobno,email);
	this.id=id;
	this.cname=cname;
	this.sal=sal;
}

public void details() {	
	System.out.println("Person details are:");
	System.out.println(this.id+"\n"+this.name+"\n"+this.cname+"\n"+this.mobno+"\n"+this.email+"\n"+this.sal);
}
public void work() {
System.out.println("Employee is working..\n");

}
}
