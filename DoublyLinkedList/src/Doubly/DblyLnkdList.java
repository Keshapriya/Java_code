package Doubly;

import java.util.Stack;

public class DblyLnkdList {
 class Node{
	 int data;
	 Node prev;
	 Node next;
	 Node(int data){
		 this.data=data;
	 }
 }
 Node head;
 
 void addLast(int data) {
	 if(head==null) {
		 head=new Node(data);
		 return;
	 }
	 Node temp=head;
	 while(temp.next!=null) {
		 temp=temp.next;
	 }
	 Node n=new Node(data);
	 temp.next=n;
	 n.prev=temp;
 }
 void addFirst(int data) {
	 Node n=new Node(data);
	 n.next=head;
	 if(head!=null)
	 head.prev=n;
	 head=n;
 }
 void addAtIndex(int data,int index) {
	 if(index==0) {
		 addFirst(data);
		 return;
	 }
	 Node temp=head;
	 while(temp!=null && index >1)
	 {
		 temp=temp.next;
		 index--;
	 }
	 Node n=new Node(data);
	 n.next=temp.next;
	 n.prev=temp;
	 temp.next=n;
	 if(n.next!=null)
		 n.next.prev=n;
 }
 int deleteFirst() {
	 if(head==null)
		 throw new IndexOutOfBoundsException("List is Empty");
	 int data=head.data;
	 head=head.next;
	 if(head!=null)
		 head.prev=null;
	 return data;
 }
 
 int deleteLast() {
	 if(head==null)
		 throw new IndexOutOfBoundsException("List is Empty");
	 Node temp=head;
	 while(temp.next!=null) {
		 temp=temp.next;
	 }
	 if(temp.prev!=null)
		 temp.prev.next=null;
	 else 
		 head=null;
	 return temp.data;
 }
 
 int delete(int index) {
	 if(index==0) {
		 return deleteFirst();
	 }
	 Node temp=head;
	 
	 while(temp.next!=null && index>0){
		 temp=temp.next;
		 index--; 
	 }
	 if(temp==null)
		 System.out.println("index not in range");
	 if(temp.prev!=null)
		 temp.prev.next=temp.next;
	 if(temp.next!=null)
		 temp.next.prev=temp.prev;
	 return temp.data;
 }
 void reverse() {
	 Node temp=null;
	 Node cur=head;
	 while(cur!=null) {
		 temp=cur.next;
		 cur.next=cur.prev;
		 cur.prev=temp;
		 if(temp==null)
			 break;
		 cur=temp;
	 }
	 head=cur;
	 }
 public boolean isPalindrome() {
	 Node slow=head;
	 Node fast=head;
	 Stack<Integer> stk=new Stack<Integer>();
	 while(fast!=null && fast.next!=null) {
		 stk.push(slow.data);
		 slow=slow.next;
		 fast=fast.next.next;
	 }
	 if(fast!=null)
       slow=slow.next;
	 while(slow!=null)
	 {
		 if(stk.pop()!=slow.data)
			 return false;
		 slow=slow.next;
	 }
	 return true;
 }
 public void display() {
	 
	 Node temp=head;
	    while(temp!=null) {
		  System.out.print(temp.data);
		  
	     if(temp.next!=null)
		 System.out.print("<->");
	     
	 temp=temp.next;
	 }
	 System.out.println();

 }
}