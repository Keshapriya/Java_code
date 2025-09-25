package com.rc.date_day;

public class MainDate {
public static void main(String[] args) {
	Date d1=new Date(7,8,2025);
	System.out.println(d1.noofDays());
	Date d2=new Date(9,9,2025);
    System.out.println(d2.noofDays());
    int diff=d2.noofDays()-d1.noofDays();
    System.out.println("No of days is: "+diff);
}
}
