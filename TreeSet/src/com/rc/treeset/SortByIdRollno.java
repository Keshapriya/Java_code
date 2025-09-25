package com.rc.treeset;

import java.util.Comparator;

public class SortByIdRollno implements Comparator<Person>{

	public int compare(Person p1,Person p2) {
		if(p1 instanceof Employee && p2 instanceof Student) {
			Employee e=(Employee) p1;
			Student s=(Student) p2;
			return s.rollno.compareTo(e.id);
		}
		else if(p1 instanceof Employee && p2 instanceof Employee) {
			Employee e=(Employee) p1;
			Employee s=(Employee) p2;
			return e.id.compareTo(s.id);
		}
		else {
			Student e=(Student) p1;
			Student s=(Student) p2;
			return e.rollno.compareTo(s.rollno);
		}
	}
}