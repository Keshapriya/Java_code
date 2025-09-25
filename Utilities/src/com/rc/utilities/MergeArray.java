package com.rc.utilities;

public class MergeArray {
public static void main(String[] args) {
	int[] arr = {2,4,6,8,9,7,3,5};
	int n=arr.length;
	int k=1;
	k%=n;
	int[] rotated=new int[n];
	for(int i=0;i<n;i++) {
		rotated[(i-k+n)%n] = arr[i];//for left rotation
		//rotated[(i+k)%n] = arr[i];//for right rotation
	}
	System.out.print("Array after Left Rotation by "+k+":");
	
	for(int num:rotated) {
		System.out.print(num+" ");
	}
}
}
