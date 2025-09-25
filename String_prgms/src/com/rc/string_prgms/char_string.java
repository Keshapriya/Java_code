package com.rc.string_prgms;

import java.util.Scanner;

public class char_string {
public static void main(String[] args) {
	boolean res = false;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the word: ");
	String str=s.nextLine();
	System.out.println("Enter the char: ");
	char ch=s.next().charAt(0);
	for(int i=0;i<str.length();i++) {
		str.charAt(i);
		if(str.indexOf(ch)>-1)
			res=true;
	}
	System.out.println(ch+" is present in the String "+res);
	s.close();
}
}
