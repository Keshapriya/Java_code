package com.miss.cons_chaining;

public abstract class Person {
	String name;
	long mobno;
	String email;
	Person(String name,long mobno,String email){
		this.name=name;
		this.mobno=mobno;
		this.email=email;
		}
abstract public void details();
}
