package day15_java;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		Thread_practical one=new Thread_practical();
		Thread_practical two=new Thread_practical();
		Thread t1=new Thread(one);
		Thread t2=new Thread(two);
		t1.setName("Abhijeet");
		t2.setName("Abhay");
		
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		System.out.println("state is: "+t1.getState());
		System.out.println();
		
		
		
	
		

	}

}
