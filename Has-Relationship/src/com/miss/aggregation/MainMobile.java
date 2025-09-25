package com.miss.aggregation;

public class MainMobile {
	 public static void main(String[]args) {
		 Mobile m=new Mobile("Xiaomi",5,12000.00);
		 Sim s = new Sim("Airtel", "5G", 78562337111l);
		 m.insertSim(s);
		 m.displayMobile();
		 if(m.sim!=null)
			  m.sim.displaySim();
			   else
				  System.out.println("Sim is not inserted,...");
		 }
	}
