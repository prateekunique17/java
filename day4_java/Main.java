package day4_java;

public class Main {

	public static void main(String[] args) {
		Doctor nath=new Doctor("Nath","orthology");
		Doctor Mnath=new Doctor("Sarthak","cadiology");
		
		System.out.println("First Doctor is: "+nath.getDrname()+", specilization: "+nath.getSpecilization());
		System.out.println("Second Doctor is: "+Mnath.getDrname()+", specilization: "+Mnath.getSpecilization());
		

	}

}
