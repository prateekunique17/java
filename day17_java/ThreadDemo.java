package day17_java;

public class ThreadDemo extends Thread {
	private int n;
	ThreadDemo(int n){
		this.n=n;
	}
	
	
	public void run() {
		try {
		Table.printtable(n);
		} catch(InterruptedException e) {}
		
		
		
	}

}
