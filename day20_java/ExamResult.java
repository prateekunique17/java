package day20_java;

public class ExamResult {
	private int marks;
	 boolean result=false;
	
	synchronized void getResult() throws InterruptedException {
		while(!result) {
			System.out.println("Wate for result.....");
			wait();
		}
		System.out.println("Marks: "+marks);
	}
	synchronized void setresult(int marks) {
		this.marks=marks;
		result=true;
		System.out.println("Examiner: result is ready");
		notify();
	}

}
