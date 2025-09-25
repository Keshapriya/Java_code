package com.rc.boxunbox;

public class Unboxing {
public static void main(String[] args) {
	char a='a';
	Character b;
	b=Character.valueOf(a);
	Character c;
	c=a;
	System.out.println(a);
	System.out.println(b.toString());//to represent non-primitive toString() method is called
	System.out.println(c.toString());
}
}
