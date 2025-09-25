package com.rc.prgms;

import java.util.HashSet;

public class substring_prime_nos {

	public static void main(String[] args) {
		String st="1723";
		int l=3;
		HashSet<Integer> primes=new HashSet<Integer>();
		for(int i=0;i+l<st.length();i++)
		{
			permute(st.substring(i,i+l).toCharArray(),new boolean[l],new StringBuilder(),primes);
		}
		System.out.println(primes);
	}


	static boolean isPrime(int n)
	{
		if(n<=1)
			return false;
		if(n%2==0)
			return n==2;
		if(n%3==0)
			return n==3;
		for(int i=5;i*i<=n;i+=6)
		{
			if(n%i==0|| n%(i+2)==0)
				return false;
		}
		return true;
	}

	static void permute(char[] ch, boolean[] rs, StringBuilder sb, HashSet<Integer> prms) {
		if(sb.length()==ch.length) {
			if(sb.charAt(0)=='0') 
				return;
		int x=Integer.parseInt(sb.toString());
		if(isPrime(x))
			prms.add(x);
		}
		else {
			for(int i=0;i<ch.length;i++) {
				if(rs[i]==false)
				{
					sb.append(ch[i]);
					rs[i]=true;
					permute(ch,rs,sb,prms);
					sb.deleteCharAt(sb.length()-1);
					rs[i]=false;
				}
			}
		}
		
	}
	}
