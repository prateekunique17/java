package day5_java;

public class out {

	public static void main(String[] args) {
		Bike b=new Bike("Royal Enfield",500);
		Human h=new Human("Abhijeet Saini",b);
		
		System.out.println("Name : "+h.getname());
		System.out.println("Model : "+h.getbike().getmodel());
		System.out.println("Cc : "+h.getbike().getEngine());

	}

}
