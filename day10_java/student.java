package day10_java;

class student implements Comparable<student>{
	private String name;
	private int rollno;
	private int age;
	
	student(String name,int rollno , int age){
		this.name=name;
		this.rollno=rollno;
		this.age=age;
	}

	@Override
	public int compareTo(student o) {
		if(age==o.age) {
			return 0;
		}
		else if(age>o.age) {
			return 1;
		}
		else {
			return -1;
		}
	}
	
	public String toString() {
		return "name: "+name+" rollno: "+rollno+" age: "+age;
	}
	
	

}
