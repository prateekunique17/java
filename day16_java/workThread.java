package day16_java;

public class workThread extends Thread{
	
	private String message;
	
	workThread(String message){
		this.message=message;
	}
	public void run() {
		System.out.println(Thread.currentThread().getName()+" message: "+message);
		process();
		System.out.println(Thread.currentThread().getName()+" message: "+message);
		
	}
	public void process() {
		try {
			Thread.sleep(200);
			run();
		}
		catch(Exception e) {
		}
	}
}
