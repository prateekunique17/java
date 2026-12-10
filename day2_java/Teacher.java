package day2_java;

public class Teacher {
	String name;
	String subject;
	int salary;
	
	void setname(String name){
		this.name=name;
	}
	void setsubject(String subject){
		this.subject=subject;
	}
	void setsalary(int salary){
		this.salary=salary;
	}
	int max=0;
	String name1;
	void maxsalary() {
		if(salary>max) {
			max=salary;
			name1=name;
		}
	}
	void getsalary() {
		System.out.println("name is:"+name1+"     max salary:"+max);
	}
	

}
