package com.rc.ArrayPrgms;

import java.util.Arrays;

public class duplicate_arraycopy {
public static void main(String[] args) {
	int[] ar= {20,45,78,99,37};
	System.out.println(Arrays.toString(ar));
	int[] cr=new int[ar.length];
	for(int i=0;i<cr.length;i++) {
		cr[i]=ar[i];
	}
	System.out.println(Arrays.toString(cr));
}
}
