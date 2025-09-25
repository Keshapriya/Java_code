package com.rc.ArrayPrgms;

import java.util.Arrays;

public class ascno {
public static void main(String[] args) {
	int ar[]= {6,2,9,4,8};
	System.out.println(Arrays.toString(ar));//before sort
	Arrays.sort(ar);
	System.out.println(Arrays.toString(ar));// after sort ascending
	int f=0,l=ar.length-1;
	while(f<l) {

	int temp=ar[f];
	ar[f]=ar[l];
	ar[l]=temp;
	f++;
	l--;
	}
	System.out.println(Arrays.toString(ar));// descending
}
}
