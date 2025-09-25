package com.rc.objectt;
//public class Emp {
//String name;
//Emp(String name){
//this.name=name;
//}
//public static void main(String[]args){
//Emp e1=new Emp("Ram");
//System.out.println(e1.name);
//Emp e2=e1;
//e2.name="Raj";
//System.out.println(e1.name);//shallow copy
//System.out.println(e2.name);
//System.out.println();
//Emp e3=new Emp(e1.name);
//e3.name="Rinku";
//System.out.println(e1.name);//deep copy
//System.out.println(e3.name);
//}
//}
import java.util.*;
class Emp{
	int id;
	String name;
	Emp(int id,String name){
	this.id=id;
	this.name=name;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("enter no. of emp's");
		int n=scan.nextInt();
		for(int i=1;i<=n;i++)
		{
			int id=1000+i;
			String name=scan.next();
			Emp e=new Emp(id,name);
			System.out.println(e.id);
			System.out.println(e.name);
		}
		scan.close();
	}
}