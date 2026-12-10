package day6_java;

public class Main1 {

	public static void main(String[] args) {
		Bank b=new Bank();
		b.addaccount(new Account("A001",2000.0));
		b.addaccount(new Account("A002",3000.0));
		
		Account found=b.findAccount("A001");
		if(found!=null) {
			System.out.println("Total account: "+b.getnumofaccount());
			System.out.println("accountno: "+found.getaccountno());
			System.out.println("balance: "+found.getbalance());
			
		}

	}

}



