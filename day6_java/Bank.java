package day6_java;
import java.util.*;
public class Bank {
	private ArrayList<Account> accounts;
	
	Bank(){
		accounts=new ArrayList<>();
	}
	
	void addaccount(Account account) {
		accounts.add(account);
	}
	
	
	Account findAccount(String accountnum) {
		
		for(Account account:accounts) {
		if(account.getaccountno().equals(accountnum)) {
			return account;
		}
		}
		return null;
		
		
	}
	int getnumofaccount() {
		return accounts.size();
	}

}
