package com.miss.aggregation;

public class Sim {
  String network;
  String type;
  long num;
  
 public Sim(String network,String type,long num) {
	 this.network=network;
	 this.type=type;
	 this.num=num;
 }
 public void displaySim() {
	 System.out.println("Sim network  :"+this.network);
	 System.out.println("Sim type     :"+this.type);
	 System.out.println("Sim number   :"+this.num);
 }
}
