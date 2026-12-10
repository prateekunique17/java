package day16_java;

public class DemonDemo {
	public static void main(String[] args) {
	race t1=new race();
	race t2=new race();
	race t3=new race();
	t1.setDaemon(true);
	t1.start();
	t2.start();
	t3.start();
	
	
	
	}
}
