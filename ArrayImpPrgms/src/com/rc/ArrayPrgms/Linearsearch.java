package com.rc.ArrayPrgms;

public class Linearsearch {
	public static void main(String[] args) {
		int[] ar= {25,36,40,51,88};
		int ele=40,index=-1;
		for(int i=0;i<ar.length;i++) {
			if(ar[i]==ele) {
				index=i;
				break;
			}
		}
			if(index!=-1)
				System.out.println(ele+" is present at "+index);
				else
					System.out.println(ele+" is not present at "+index);
	}
  }
