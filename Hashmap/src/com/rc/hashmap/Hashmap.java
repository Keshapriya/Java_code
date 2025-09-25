package com.rc.hashmap;
import java.util.HashMap;

public class Hashmap {
public static void main(String[] args) {
	HashMap<String,String> hs=new HashMap();
	hs.put("animal", "vivo");
	hs.put("cat", "kitten");
	hs.put("Dog", "puppy");
	hs.put("bird", "samsung");
	hs.put("dog", "kitten");
	hs.put(null, null);
	hs.put(null,"tommy");
	System.out.println(hs);
	
	
}
}
