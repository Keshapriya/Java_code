package Hierarchical_Inheritance;

import java.util.ArrayList;
import java.util.Collections;

public class MainDept {
public static void main(String[] args) {
	ArrayList<Dept> dpt=new ArrayList<>();
	dpt.add(new CS(8000.00,350.00));
	dpt.add(new Civil(5000.00,250.00));
	dpt.add(new Mechanical(6500.00,300.00));

	
	Collections.sort(dpt);
	
	for(Dept d:dpt) {
		System.out.println(d);
		d.conductInternal();
		if(d instanceof CS) {
			CS cs=(CS)d;
			cs.conductPgmLab();
		}
		else if(d instanceof Civil) {
			Civil c=(Civil)d;
			c.conductSurveyLab();
		}
		else {
			Mechanical m=(Mechanical)d;
			m.conductCNCLab();
		}
	}
 }
}
