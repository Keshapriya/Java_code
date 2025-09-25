package com.rc.ArrayPrgms;

import java.util.Arrays;

public class union_2arrys {
	public static void main(String[] args) {
		int[] a= {1,2,3,4};
		System.out.println("first array: "+Arrays.toString(a));
		int[] b= {3,4,5,6};
		System.out.println("second array: "+Arrays.toString(b));
       int[] result=union(a,b);
		System.out.println("Union array is: "+Arrays.toString(result));
	}
	public static int[] union(int a[],int b[]) {
		int[] rs=new int[a.length+b.length];
		for(int i=0;i<a.length;i++)
		{
			rs[i]=a[i];
		}
		int in=a.length;
		    for(int i=0;i<b.length;i++) {
			   int j=0;
		         for(;j<a.length;j++) {
		    	       if(b[i]==a[j])
		    		   break;
		         }
		    if(j==a.length) 
		    	rs[in++]=b[i];
		}
		int[] res=new int[in];
		   for(int i=0;i<in;i++) {
			res[i]=rs[i];
		   }
	return res;
}
}
