package com.rc.string_prgms;

import java.util.Scanner;

public class Freq_ofchar {

public static void main(String[] args) {
	int count=0;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the word: ");
	String str=s.nextLine();
	System.out.println("Enter the char to count: ");
	char ch=s.next().charAt(0);
	for(int i=0;i<str.length();i++) {
		char c=str.charAt(i);
		if(c==ch)
			count++;
	}
	System.out.println(ch+" is present "+count+" times");
	s.close();
}
}
