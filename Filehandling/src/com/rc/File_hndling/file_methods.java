package com.rc.File_hndling;
import java.io.File;

public class file_methods {
	public static void main(String[] args) {
		
File f=new File("C:\\corejava");
System.out.println(f.exists());
f.mkdir();
System.out.println(f.exists());
f.delete();
System.out.println(f.exists());
File f1=new File("C:\\python");
System.out.println(f1.exists());
f1.mkdir();
System.out.println(f1.exists());
f1.delete();
System.out.println(f1.exists());
f.equals(f1);
	}
}

