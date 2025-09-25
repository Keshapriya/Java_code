package com.miss.composition;

public class MainCar {
public static void main(String[]args) {
	Engine e=new Engine("petrol",200,4);
    Car c=new Car("BMW","Black",10000000,e);
    c.CarDetails();
    c.engine.EngineDetails();
  
}
}
