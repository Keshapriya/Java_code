package com.rc.mainexcep ;

import java.util.Scanner;

public class MainExcp1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter the password");
		String st = sc.next();
		
		if(st.length()<8)
			throw new NullPointerException("Minimum length must be 8");
		
		if(!Validpassword(st))
			throw new ArithmeticException("It must have one Uppercase and one digit and one spec char alphabet");
		System.out.println("Your password is valid");
		
		if(!Confirmpassword(st))
			throw new IndexOutOfBoundsException("It must be same password");
		System.out.println("Your password should match");
		sc.close();
	}
	public static boolean Validpassword(String st)
	{
		boolean hasBig = false , hasSmall = false , hasdigit = false , hasSpec = false;
		char[] ch = st.toCharArray();
		for(int i=0 ; i<ch.length ; i++)
		{
			if(!Character.isLetterOrDigit(ch[i]))
				hasSpec = true;
			
			if(Character.isUpperCase(ch[i]))
				hasBig = true;
			
			if(Character.isLowerCase(ch[i]))
				hasSmall = true;
			
			if(Character.isDigit(ch[i]))
				hasdigit = true;
		}
		return hasBig && hasSmall && hasdigit && hasSpec;
	}
	
	public static boolean Confirmpassword(String st)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the password to Confirm");
		String s = sc.next();
		sc.close();
		return st.equals(s);
	}
}