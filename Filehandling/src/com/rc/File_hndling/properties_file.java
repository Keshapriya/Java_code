package com.rc.File_hndling;
import java.io.FileInputStream;
import java.util.Properties;

public class properties_file {
public static void main(String[] args) {

	Properties pros=new Properties();
	try(FileInputStream fin=new FileInputStream("D:\\corejava\\dbconfig.properties")){
		pros.load(fin);
		Object un=pros.get("Username");
		Object pswd=pros.get("Password");
		Object url=pros.get("URL");
		System.out.println(un);
		System.out.println(pswd);
        System.out.println(url);
	}
	catch(Exception e) {
		System.out.println(e);
	}
}
}
