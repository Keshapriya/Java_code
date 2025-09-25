package com.rc.ArrayPrgms;

import java.util.Arrays;

public class Dltdduplicate {
public static void main(String[] args) {
	int[] ar= {1,2,2,3,4,4,5};
	System.out.println(Arrays.toString(ar));
	int[] br=new int[ar.length];
	int x=0;
	for(int i=0;i<ar.length;i++)
	{
		int j=0;
		for(;j<x;j++) {
			if(ar[i]==br[j])
				break;
		}
		if(j==x) {
			br[x]=ar[i];
		x++;
		}
	}
	System.out.println(Arrays.toString(br));
	
	int[] cr=new int[x];
	for(int i=0;i<x;i++) {
		cr[i]=br[i];
	}
	System.out.println(Arrays.toString(cr));
}
}
