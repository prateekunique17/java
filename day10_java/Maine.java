package day10_java;
import java.util.*;
public class Maine {

	public static void main(String[] args) {
		List<student> al=new ArrayList<>();
		al.add(new student("Abhijeet",101,18));
		al.add(new student("Anmol",102,19));
		al.add(new student("Abhay",103,20));
		Collections.sort(al);
		
		for(student i:al) {
//			 student s=i;
			System.out.println(i);
		}
		
		

	}

}
