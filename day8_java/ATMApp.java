package day8_java;
import java.util.*;
public class ATMApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Account a=new Account("A001",500);
		
		int num=sc.nextInt();
		try {
			performWithdrowl(a,num);
		}
		catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		catch(InsufficientFundsException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("transaction finished");
		}
		System.out.println("current amount: "+a.getBalance());

	}
	
	static void performWithdrowl(Account a,int n) {
		a.withdrow(n);
	}

}
