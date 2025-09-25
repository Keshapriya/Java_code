package com.miss.multiple_inheritance;

public interface Employee {
public static final int id=20;
void work();
public default void eat() {
	System.out.println("Emp is eating chapathi");
}
public static void sleep() {
	System.out.println("Emp is sleeping..");
}
}
