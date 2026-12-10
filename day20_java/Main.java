package day20_java;

public class Main {
	public static void main(String[] args) {
		ExamResult e=new ExamResult();
		Student s=new Student(e);
		Examiner t=new Examiner(e,85);
		s.start();
		t.start();
		
	}

}
