package day14_java;

public class demo extends Thread{
	private String username;
	private String password;
	int count=0;
	
	demo(String username,String password){
		this.username=username;
		this.password=password;
	}
	String getusername() {
		return username;
	}
	
	int getcount() {
		return count;
	}
	
	String getpassword() {
		return password;
	}
	public void run() {
		count++;
		System.out.println(Thread.currentThread().getName()+" "+getusername()+" "+getpassword());
	}
	
	

}
