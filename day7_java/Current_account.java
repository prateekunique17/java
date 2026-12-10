package day7_java;

public class Current_account extends Account {
	private  double overdraftlimit;
	Current_account(String account_no,double balance,double overdraftlimit){
		super(account_no,balance);
		this.overdraftlimit=overdraftlimit;
	}
	
	double getoverdraftlimit() {
		return overdraftlimit;
	}
	
	boolean withdraw(double amount) {
		if(amount>0 && amount<=(balance+overdraftlimit)) {
			balance-=amount;
			return true;
		}
		return false;
	}
	
	

}
