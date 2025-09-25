package com.rc.treeset;

public class Student extends Person{
Integer rollno;
double marks;
public Student(String name, Long mob, Integer rollno, double marks) {
	super(name, mob);
	this.rollno = rollno;
	this.marks = marks;
}
@Override
public String toString() {
	return "Student [rollno=" + rollno + ", marks=" + marks + "]";
}

}
