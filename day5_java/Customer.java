package day5_java;

public class Customer {
	private String name;
	private Account account;
	
	Customer(String name,Account account){
		this.name=name;
		this.account=account;
	}
	
	String getname() {
		return name;
	}
	
	Account getaccount() {
		return account;
	}
}
