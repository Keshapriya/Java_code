package com.rc.treeset;

import java.util.ArrayList;
import java.util.Collections;

public class MainClass {
public static void main(String[] args) {
	ArrayList<Person> people=new ArrayList<>();
    people.add(new Employee("jim",4567898765l,101,50000.00));
    people.add(new Student("john",98452635l,121,56.60));
    people.add(new Employee("jack",789652365l,109,9500.00));
    people.add(new Student("jhonny",985217451l,124,78.90));

    Collections.sort(people,new SortByIdRollno());
    for(Person p:people) {
    	System.out.println(p);
    }
}
}
