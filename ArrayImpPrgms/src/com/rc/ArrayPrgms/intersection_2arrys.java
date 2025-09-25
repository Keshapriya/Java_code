package com.rc.ArrayPrgms;

import java.util.Arrays;

public class intersection_2arrys {
public static void main(String[] args) {
	int [] a= {1,2,3,4};
	int[] b= {3,4};
	int[] result=intersection(a,b);
	System.out.println(Arrays.toString(result));
}
public static int[] intersection(int[] a, int[] b)
	{
	int[] rs=new int[a.length];
	int in=0;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<b.length;j++) {
			if(a[i]==b[j]) {
				rs[in]=a[i];
				in++;
				break;
			}
		}
	}
int[] res=new int[in];
for(int i=0;i<res.length;i++) {
	res[i]=rs[i];
}
 return res;
}
}

