package day25_java;
import java.util.*;

public class Student {
//	T a;
//	T b;
//	public Student(T a,T b) {
//		this.a=a;
//		this.b=b;
//	}
//	
//	public T geta() {
//		return a;
//	}
//	
//	public void seta(T a) {
//		this.a=a;
//	}
//	public T getb() {
//		return b;
//	}
//	public void setb(T b) {
//		this.b=b;
//	}
	
	static <E> E total(E a) {
		return a;
	}
	
	static <E extends Number> double total(E a,E b) {
		return a.doubleValue()+b.doubleValue();
	}
	
	public static double total(List<? extends Number> numbers) {
		double sum=0.0;
		for(Number number:numbers) {
			sum+=number.doubleValue();
		}
		return sum;
	}

}
