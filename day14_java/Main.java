package day14_java;

public class Main {

	public static void main(String[] args) {
		
//		for(int i=0;i<=10;i++) {
//			
//			demo one=new demo("Abhijeet","Abhi@1234");
//			demo two=new demo("Anmol","Anmol@1235");
//			one.start();
//			two.start();
//		}
//		System.out.println(Thread.activeCount());
		
		
		race one=new race();
		race two=new race();
		one.setPriority(1);
		one.start();
		two.start();
		
	}

}
