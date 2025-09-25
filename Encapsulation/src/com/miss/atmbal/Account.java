package com.miss.atmbal;

public class Account {
private double balance;
public double getBalance() {
	return this.balance;
}
public void setBalance(double bal) {
	if(bal>0 && bal%100==0)
		this.balance=this.balance+bal;
		else
			System.out.println("ATM accepts only the multiples of 100");
}
}
