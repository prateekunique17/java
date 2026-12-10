package day24_java;

public class Main {
	static int sub(int a,int b) {
		return a-b;
	}

	public static void main(String[] args) {
		
//		jodo add=(int a,int b)->a+b;
//		jodo sub=(int a,int b)->a-b;
//		jodo mul=(int a,int b)->a*b;
//		jodo div=(int a,int b)->a/b;
		
		area rectangle=(int l,int b)->2*(l+b);
		area square=(int l,int b)->l*b;
		area triangle=(int l,int b)->(l+b)/2;
		System.out.println("rectangle = "+rectangle.Area(3,2));
		System.out.println("triangle = "+triangle.Area(3,2));
		System.out.println("square = "+square.Area(3,2));
		
		
		
		

	}

}
