package com.rc.ArrayList;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class prgm1 {
	
    public static void main(String[] args) {
	   
    	ArrayList a1=new ArrayList();
    	a1.add(10);
    	a1.add(20);
    	a1.add(11.4);
    	a1.add("ABC");
    	a1.add(null);
    	a1.add(25);
    	System.out.println(a1);
    	a1.add(2,35);
    	System.out.println(a1);
    	a1.set(5, 15);//replace the prev ele
    	System.out.println(a1);
    	a1.add(7,120);
    	System.out.println(a1);
}
}
