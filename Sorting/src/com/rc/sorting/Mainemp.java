package com.rc.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Mainemp {
public static void main(String[] args) {
	ArrayList<Emp> employeeList= new ArrayList<Emp>();
	employeeList.add(new Emp(24,"darshan",5000.0));
	employeeList.add(new Emp(14,"harish",999.0));
	employeeList.add(new Emp(9,"chinnu",30000.0));
	Collections.sort(employeeList,new SortbySal());
	Iterator<Emp> employee=employeeList.iterator();
	while(employee.hasNext()) {
		System.out.println(employee.next());
	}
	
}
}
