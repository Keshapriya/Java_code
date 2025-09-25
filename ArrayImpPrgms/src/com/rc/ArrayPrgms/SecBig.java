package com.rc.ArrayPrgms;
import java.util.Arrays;
import java.util.Scanner;

public class SecBig {
public static void main(String[] args) {

	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the size of an element:");
	int n=sc.nextInt();
	int[] x=new int[n];
	System.out.println("Enter "+n+" values");
	for(int i=0;i<n;i++)
	{
		x[i]=sc.nextInt();
	}
	System.out.println(Arrays.toString(x));
	sc.close();
 
	System.out.println("Second Biggest no is: "+getSecBiggest(x));
	System.out.println("Second Smallest no is: "+getSecSmallest(x));
	}
	static int getSecBiggest(int[]ar) {
		int big=ar[0];
		int secbig=ar[0];
		for(int i=1;i<ar.length;i++) {
			if(ar[i]>big) {
				secbig=big;
				big=ar[i];	
			}
			else if(ar[i]>secbig && ar[i]!=big)
				secbig=ar[i];
		}
		return secbig;
		}
	static int getSecSmallest(int[]ar) {
		int small=ar[0];
		int secsmall=ar[0];
		for(int i=1;i<ar.length;i++) {
			if(ar[i]<small) {
				secsmall=small;
				small=ar[i];	
			}
			else if(ar[i]<small && ar[i]!=small)
				secsmall=ar[i];
		}
		return secsmall;
		}
}

