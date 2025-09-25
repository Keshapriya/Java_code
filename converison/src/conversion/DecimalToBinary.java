package conversion;
import java.util.Scanner;
public class DecimalToBinary {
public static void main(String[]args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the decimal number:");
	int dec=s.nextInt();
	while(dec>0) {
		int rem=dec%2;
		int binary=rem+binary;
		dec=dec/2;
	}
	s.close();
}
}
