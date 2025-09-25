package com.rc.date_day;
import java.lang.String;
import java.util.Scanner;
public class date_day {

	static String getDayName(int dd, int mm, int yy) {
		String[] dname= {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
		int[] month={0,31,28,31,30,31,30,31,31,30,31,30,31};
		
		if(yy%400==0||yy%4==0&&yy%100!=0)
			month[2]=29;
		int y=yy-1;
		int days=y*365+y/400+y/4-y/100;
		for(int i=1;i<mm;i++) {
days=days+month[i];
	}
	days=days+dd;
	return dname[days%7];
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the dd:");
		System.out.println("enter the mm:");
		System.out.println("enter the yy:");
		int dd=sc.nextInt();
		int mm=sc.nextInt();
		int yy=sc.nextInt();
		String Dayname=getDayName(dd,mm,yy);
		System.out.println("Day name: "+Dayname);
		sc.close();
	}
}

