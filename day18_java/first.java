package day18_java;

public class first extends Thread {
	final String resorce1="India";
	final String resorce2="Modi"; 
	public void run() {
		synchronized (resorce1) {
			System.out.println("Thread1 is occupied");
		
		try {
			Thread.sleep(1000);
		}catch(Exception e) {}
		synchronized (resorce2 ) {
			System.out.println("Thread 2 is occupied");
		}
		
	}
	
	}
}
