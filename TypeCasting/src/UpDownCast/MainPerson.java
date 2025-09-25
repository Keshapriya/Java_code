package UpDownCast;
import java.util.Scanner;
public class MainPerson {
public static void main(String[]args) {
	Scanner ss=new Scanner(System.in);
	System.out.println("Enter option:");
	System.out.println("1.Student\n2.Employee");
	int x=ss.nextInt();
	if(x==1)
		takeObject(new Student("Ravi","11am"));
	else
		takeObject(new Employee("Ram","10am"));
	ss.close();
}

public static void takeObject(Person p) {
	if(p instanceof Student)
	{
		Student s=(Student)p;
		s.studying();
	}
	else {
		Employee e=(Employee)p;
		e.working();
	}
}
}
