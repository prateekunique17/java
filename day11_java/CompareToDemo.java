package day11_java;

import java.util.*;

public class CompareToDemo {

	public static void main(String[] args) {
		ArrayList<student> arr=new ArrayList<>();
		
		arr.add(new student(12,32,"ram"));
		arr.add(new student(10,40,"sham"));
		arr.add(new student(14,35,"raman"));
		arr.add(new student(15,38,"baman"));
		arr.add(new student(11,35,"honey"));
		for(student s:arr) {
			System.out.println(s.getName()+" "+s.getRoll()+" "+s.getAge());
		}
		Collections.sort(arr,new NameFilter());
		
		
		for(student s:arr) {
			System.out.println(s.getName()+" "+s.getRoll()+" "+s.getAge());
		}
		
		System.out.println("*****************************************");
		Collections.sort(arr,new rollnoFilter());
		for(student s:arr) {
			System.out.println(s.getName()+" "+s.getRoll()+" "+s.getAge());
		}
	
		

	}

}
