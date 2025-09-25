package Runtimepoly;
import java.util.*;
public class MainClass {
public static void main(String[]args) {
	Scanner ss=new Scanner(System.in);
	System.out.println("Enter option");
    System.out.println("1.ola\n2.uber\n3rapido");
    int x=ss.nextInt();
    if(x==1) {
    	
    }
    else if(x==2) {
    	
    }
    else {
    	
    }
    ss.close(); 
}
public static void takeObject(BookingApp b) {
	if(b instanceof Ola) {
		Ola o=(Ola)b;
		o.booking();
	}
	else if(b instanceof Uber) {
		Uber u=(Uber)b;
		u.booking();
	}
	else {
		Rapido r=(Rapido)b;
		r.booking();
	}
}
}
