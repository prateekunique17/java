package day11_java;

public class student {
	private int roll;
	private int age;
	private String name;
	
	student(int roll,int age, String name){
		this.roll=roll;
		this.age=age;
		this.name=name;
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	

}
