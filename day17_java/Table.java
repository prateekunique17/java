package day17_java;

public class Table {
	
	synchronized static void printtable(int number) throws InterruptedException {
		
	
		for(int i=0;i<=10;i++) {
			System.out.println(number+"*"+i+"="+number*i);
			Thread.sleep(100);
		}
		
	}

}
