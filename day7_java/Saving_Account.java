package day7_java;

public class Saving_Account extends Account {
	private double interest_rate;
	
	Saving_Account(String account_no,double balance,double interest_rate){
		super(account_no,balance);
		this.interest_rate=interest_rate;
	}
	double getinterest_rate() {
		return interest_rate;
	}
	void applied_interest() {
		double interest=balance*(interest_rate/100.0);
		deposit(interest);
	}

}
