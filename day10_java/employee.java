package day10_java;

public class employee implements Comparable<employee>{
	private String name;
	private int salary;
	
	employee(String name,int salary){
		this.name=name;
		this.salary=salary;
	}
	
	public int compareTo(employee o) {
		if(salary==o.salary) {
			return 0;
		}
		else if(salary>o.salary) {
			return 1;
		}
		else {
			return -1;
		}
	}
	public String toString() {
		return "employee name: "+name+" salary: "+salary;
	}

}
