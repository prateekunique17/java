package day12_java;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		runable r=new runable();
		runable s=new runable();
		Thread t1=new Thread(r);
		Thread t2=new Thread(s);
		t1.setName("Mohan");
		t2.setName("Sohan");
		t1.start();
		t2.start();

	}

}
