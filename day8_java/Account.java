package day8_java;

public class Account {
	final private String id;
	private int balance;
	private int attempt;
	Account(String id,int balance){
		this.id=id;
		this.balance=balance;
	}
	
	void withdrow(int amount) throws IllegalArgumentException{
		if(amount<balance && amount>0) {
			balance-=amount;
		}
		if(amount<0) {
			throw new IllegalArgumentException("Amount cannot be 0");
		}
		if(amount>balance) {
			throw new InsufficientFundsException("Insufficient balance");
		}
		attempt++;
	}
	int getBalance() {
		return balance;
	}
	
}
