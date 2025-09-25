package Doubly;

public class MainDblyLnkdLst {
 public static void main(String[]args) {
	 DblyLnkdList d=new DblyLnkdList();
	 d.addLast(20);
	 d.addLast(40);
	 d.addLast(60);
	 d.display();
	 d.addFirst(11);
	
	 d.addFirst(12);
	 d.display();
	 System.out.println(d.deleteFirst());
	 d.display();
	 System.out.println(d.deleteLast());
	 d.display();
	 d.addAtIndex(34,1);
	 d.display();
	 System.out.println(d.delete(2));
	 d.display();
	 d.reverse();
	 d.display();
	 System.out.println(d.isPalindrome());
	 d.deleteLast();
	 d.addLast(40);
	 d.display();
	 System.out.println(d.isPalindrome());
 }
 
}
