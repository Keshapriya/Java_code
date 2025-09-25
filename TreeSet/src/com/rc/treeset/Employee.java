package com.rc.treeset;

public class Employee extends Person{
Integer id;
double sal;
public Employee(String name, Long mob, Integer id, double sal) {
	super(name, mob);
	this.id = id;
	this.sal = sal;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", sal=" + sal + "]";
}

}
