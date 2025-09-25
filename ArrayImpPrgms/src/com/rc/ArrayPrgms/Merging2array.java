package com.rc.ArrayPrgms;

import java.util.Arrays;

public class Merging2array {
public static void main(String[] args) {
	int[] ar1= {45,67,88};
	System.out.println("first array: "+Arrays.toString(ar1));
	int[] ar2= {36,77,21};
	System.out.println("second array: "+Arrays.toString(ar2));
	int[] temp=new int[ar1.length+ar2.length];
	for(int i=0;i<ar1.length;i++)
	{
		temp[i]=ar1[i];
	}
	for(int i=0;i<ar2.length;i++)
	{
		temp[ar1.length+i]=ar2[i];
	}
		System.out.println("merged array is: "+Arrays.toString(temp));

}
}
