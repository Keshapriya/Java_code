package com.rc.equals;

public class Employee {
int id;
String name;
double sal;
public Employee(String name) {
	this.name = name;

}

public String toString() {
	System.out.println("name:"+name);
	return "";
	
}
public boolean equals(Object o) {
	Employee e= (Employee)o;//Object o=e2(new employee())
	return this.name==e.name;
}
public static void main(String[] args) {
	Employee e1=new Employee("R");
	Employee e2=new Employee("Ram");
	System.out.println(e2);
//	System.out.println(e1.equals(e2));
	
}
}
