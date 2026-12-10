package day13_java;

public class sleep extends Thread {
	
	public void run() {
		for(int i=0;i<=10;i++) {
			try {
			System.out.println(Thread.currentThread().getName()+" "+i+" ");
			Thread.sleep(1000);
			}
			catch(Exception e) {}
		}
	}
	
}
