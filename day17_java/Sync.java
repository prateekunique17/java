package day17_java;

public class Sync {
	public static void main(String[] args) throws InterruptedException  {
		ThreadDemo t=new ThreadDemo(7);
	try {	
	t.start();
	Thread.sleep(1000);
	}
	catch(Exception e) {}
	t.join();
	
	ThreadDemo t1=new ThreadDemo(8);
	try {	
		t1.start();
		Thread.sleep(1000);
		}
		catch(Exception e) {}
	t1.join();
	
	ThreadDemo t2=new ThreadDemo(9);
	t2.start();
	t2.join();
	
	
	
	
	}
	
	

}
