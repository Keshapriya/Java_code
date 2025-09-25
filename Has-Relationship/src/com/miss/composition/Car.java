package com.miss.composition;

public class Car {
String brand;
String color;
int price;
Engine engine;

public Car(String brand,String color,int price,Engine engine) {
 this.brand=brand;
 this.color=color;
 this.price=price;
 this.engine=engine;
}
public void CarDetails() {
 System.out.println("Car brand  :"+ this.brand);
 System.out.println("Car color  :"+ this.color);
 System.out.println("Car price  :"+ this.price);
}
}
