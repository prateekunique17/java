package day6_java;

public class Main {

	public static void main(String[] args) {
		Teacher t=new Teacher("MNath","Swift");
		detail d=new detail(500000,t);
		
		System.out.println("Name: "+d.getModel().getname());
		System.out.println("Car Model: "+d.getModel().getmodel());
		System.out.println("Name: "+d.getprice());

	}

}


