package day7_java;

public class Account {
	private String account_no;
			double balance;
	Account(String account_no,double balance){
		this.account_no=account_no;
		this.balance=balance;
	}
	String getaccountno() {
		return account_no;
	}
	
	double getbalance() {
		return balance;
	}
	void deposit(double amount) {
		balance+=amount;
	}
	
	boolean withdraw(double amount) {
		if(amount>0 && balance>=amount) {
			balance-=amount;
			return true;
		}
		return false;
		
	}
}
