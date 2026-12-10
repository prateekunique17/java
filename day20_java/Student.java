package day20_java;

public class Student extends Thread{
	ExamResult Result;
	
	Student(ExamResult Result){
		this.Result=Result;
		
		
	}
	public void run() {
		try {
			Result.getResult();
		} catch (InterruptedException e) {}
		
		
	}

}
