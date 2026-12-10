package day6_java;

public class Account {
	private String accountno;
	private double balance;
	
	Account(String accountno,double balance){
		this.accountno=accountno;
		this.balance=balance;
	}
	
	String getaccountno() {
		return accountno;
	}
	double getbalance() {
		return balance;
	}

}
