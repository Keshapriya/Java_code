package com.rc.ArrayPrgms;

import java.util.Arrays;
import java.util.Scanner;

public class Smallno {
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

		int sm=getSmallest(x);
		System.out.println("Smallest no is: "+sm);
		}
		static int getSmallest(int[]ar) {
			int small=ar[0];
			for(int i=1;i<ar.length;i++) {
				if(ar[i]<small)
					small=ar[i];
			}
			return small;
			}
		}
