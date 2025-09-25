package UpDownCast;
public class Student extends Person {
String classtime;
Student(String name,String classtime) {
  super(name); 
  this.classtime=classtime;
}
public void studying() {
	System.out.println(super.name+ " started studying at " +this.classtime);
}
}
