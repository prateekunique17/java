package day6_java;

public class Teacher {
	private String name;
	private String model;
	
	Teacher(String name,String model){
		this.name=name;
		this.model=model;
	}
	
	String getname() {
		return name;
	}
	String getmodel() {
		return model;
	}
}
