package org.heartiestmind;
import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
public class JsonReader {
	
		
		public static void main(String[] args) throws Exception{
			JSONParser j=new JSONParser();
			FileReader f=new FileReader("C:\\Users\\kesha\\eclipse-workspace\\bugbattle\\src\\main\\resources\\productinfo.json");
		    Object o=j.parse(f);
		    JSONObject details=(JSONObject)o;
		    String Name=(String) details.get("product name");
		    Long ID=(Long) details.get("product id");
		    String Color=(String) details.get("product color");
		    System.out.println("Product Name: "+	Name);
		    System.out.println("Product ID: "+ID);
		    System.out.println("Product color: "+Color);
		}
	}
