package day5_java;

public class Human {
	private String name;
	private Bike bike;
	
	Human(String name,Bike bike){
		this.name=name;
		this.bike=bike;
	}
	 String getname() {
		 return name;
	 }
	 Bike getbike() {
		 return bike;
	 }
}
