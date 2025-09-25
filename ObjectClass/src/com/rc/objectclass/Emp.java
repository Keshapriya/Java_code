package com.rc.objectclass;

public class Emp {
int id=10;
String name="tom";
public String toString() {
	return "Id :"+id+", Name :"+name;
}
public static void main(String[] args) {
	Emp e=new Emp();
	System.out.println(e);
}
}
