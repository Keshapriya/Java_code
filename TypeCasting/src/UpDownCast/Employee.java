package UpDownCast;
public class Employee extends Person{
String logintime;
Employee(String name,String logintime) {
  super(name);
  this.logintime=logintime;
}
public void working() {
	System.out.println(super.name+" started working at "+this.logintime);
}
}
