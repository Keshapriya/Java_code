package cat;

public class Bottle {
	String capacity = "2l";
	int price = 40;

	public static void main(String[] args) {
	Bottle b = new Bottle();
	System.out.println(b.capacity);
	System.out.println(b.price);
	Bottle b1 = new Bottle();
	b1.capacity = "1l";
	b1.price = 20;
	System.out.println(b1.capacity);
	System.out.println(b1.price);
	
	}

}
