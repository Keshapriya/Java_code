package com.rc.string_prgms;

import java.util.Scanner;

public class Alph_dig_spl {
public static void main(String[] args) {
	int alph=0,dig=0,spl=0;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the word: ");
	String str=s.nextLine();
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(ch>='A' && ch<='Z'||ch>='a' && ch<='z')
			alph++;
		else if(ch>='0' && ch<='9')
			dig++;
		else
			spl++;
	}
	System.out.println("alphabets: "+alph+"\nDigits: "+dig+"\nSpecial: "+spl);
	s.close();
}
}
