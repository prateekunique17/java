package day18_java;

public class DeadLockDemo {

	public static void main(String[] args) {
		first f=new first();
		seconde s=new seconde();
		f.start();
		s.start();
		

	}

}
