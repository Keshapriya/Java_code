package com.rc.ArrayPrgms;

import java.util.Arrays;

public class Builtin_clone {
public static void main(String[] args) {
	int[] ar= {45,67,88,73,11};
	int[] br= Arrays.copyOf(ar, ar.length);// copying using copyOf()
	int[] cr=ar.clone();// cloning duplicating
	System.out.println(Arrays.toString(ar));
	System.out.println(Arrays.toString(br));
    System.out.println(Arrays.toString(cr));
}
}
