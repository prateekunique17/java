package day5_java;

public class Main {

	public static void main(String[] args) {
		Account a=new Account("A001",1000);
		Customer c=new Customer("Abhijeet Saini",a);
		System.out.println("Customer: "+c.getname());
		System.out.println("Account: : "+c.getaccount().getaccountno());
		System.out.println("Balance: "+c.getaccount().getbalance());
	}

}
