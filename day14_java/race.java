package day14_java;

public class race extends Thread {
	String winner=null;
	public void run() {
		for(int i=0;i<=10;i++) {
//			System.out.println(Thread.currentThread().getName()+" "+i);
		}
		if(winner==null) {
			winner=Thread.currentThread().getName();
			System.out.println("winner : "+winner);
		}
	}
	

}
