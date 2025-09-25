package com.rc.utilities;

import java.util.Arrays;

public class ArmstrongArray {
public static long power(int base,int exp) {
long po=1;
for(int i=exp;i>=1;i--) {
	po=po*base;
}
return po;
}
public static boolean isArmStrong(int n) {
	int count=0;
	int temp=n;
	long temp2=n;
	while(temp!=0) {
		temp/=10;
		count++;
	}
	long tot=0;//tot=total
	while(n!=0) {
		int digit =n%10;
		tot=tot+power(digit,count);
		n/=10;
	}
	return temp2 == tot?true:false;
}
public static void main(String[] args) {
	//System.out.println(isArmStrong(123));//false except 153,370,371,407,1634,8208,9474 all nos are not armstrong
    long armsarr[] =new long[20];
    int count=0;
    for(int i=1; i<=100000 && count<armsarr.length; i++) {
    	if(isArmStrong(i)) {
    		armsarr[count]=i;
    		count++;
    	}
    }

//ArrayOps.printArray(armsarr);
    System.out.println(Arrays.toString(armsarr)); // ✅ Now it prints the result
} 
}
