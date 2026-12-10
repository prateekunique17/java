package day15_java;

public class Thread_practical implements Runnable{
	
	public void run() {
		try {
		for(int i=0;i<10;i++) {
		Thread.sleep(200);
		System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getState());
		}
		}catch(Exception e) {}
	}
	

}
