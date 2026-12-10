package day7_java;

public class Main {

	public static void main(String[] args) {
		Saving_Account sa=new Saving_Account("SAV-101",1000.0,500.0);
		Current_account ca=new Current_account("CUR-202",500.0,200.0);
		
		System.out.println("saving Account no: "+sa.getaccountno());
		System.out.println("saving account balance: "+sa.getbalance());
		
		
		System.out.println();
		
		
		sa.applied_interest();
		System.out.println("saving after interest: "+sa.getbalance());
		System.out.println();
		
		
		System.out.println("current account no: "+ca.getaccountno());
		System.out.println("balance of current account no: "+ca.getbalance());
		
		System.out.println("over Draft Limit : "+ca.getoverdraftlimit());
		ca.withdraw(100.0);
		System.out.println("balance after withdraw : "+ca.getbalance());
		

	}

}
