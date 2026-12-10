package day20_java;

public class Examiner extends Thread{
	ExamResult Result;
	int marks;
	
	Examiner(ExamResult Result,int marks){
		this.Result=Result;
		this.marks=marks;
		
		
	}
	public void run() {
		try {
		Thread.sleep(3000);
		
			Result.setresult(marks);
		}catch(Exception e) {}
	}

}
