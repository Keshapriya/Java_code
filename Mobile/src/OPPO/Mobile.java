package OPPO;

public class Mobile {
 String brand = "oppo k12x";
 int price = 12500;
 String size = "10cm";
 String ram = "5gb";

void switchon() { 
	System.out.println(brand+"powerbutton is used to on");
}
void playgames() {
	System.out.println("I like to play candycrush saga");
}
void listenmusic() {
	System.out.println("its one of my hobby ");
}
void switchoff() {
	System.out.println(brand+"powerbutton is used to off");
 }

public static void main(String[] args) {
	Mobile s= new Mobile();
	s.switchon();
	Mobile p= new Mobile();
	p.playgames();
	Mobile l= new Mobile();
	l.listenmusic();
	Mobile s1= new Mobile();
    s1.switchoff();
 }
}