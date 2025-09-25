package com.rc.utilities;
import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Read_json {
	
	public static void main(String[] args) throws Exception{
		JSONParser j=new JSONParser();
		FileReader f=new FileReader("C:\\Users\\kesha\\eclipse-workspace\\Utilities\\src\\com\\rc\\utilities\\mydata.json");
	    Object o=j.parse(f);
	    JSONObject details=(JSONObject)o;
	    String username=(String) details.get("Username");
	    String password=(String) details.get("Password");
	    String url=(String) details.get("URL");
	    Long age=(Long) details.get("Age");
	    System.out.println("Name: "+username);
	    System.out.println("Pswd: "+password);
	    System.out.println("url: "+url);
	    System.out.println("Age: "+age);
	}
}
