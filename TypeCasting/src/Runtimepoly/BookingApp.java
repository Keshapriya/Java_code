package Runtimepoly;

public class BookingApp {
String pickuppoint;
String droppoint;
BookingApp(String pickuppoint,String droppoint){
this.pickuppoint=pickuppoint;
this.droppoint=droppoint;
}
public void booking() {
	System.out.println(this.pickuppoint+" is the start loc and end loc is "+this.droppoint);
}
}
