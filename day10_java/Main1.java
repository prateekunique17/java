package day10_java;
import java.util.*;
public class Main1 {

	public static void main(String[] args) {
		ArrayList<employee> arr=new ArrayList<>();
		
		arr.add(new employee("Abhay",100000));
		arr.add(new employee("Abhi",200000));
		
		arr.add(new employee("Anmol",250000));
		Collections.sort(arr.reversed());
		for(employee e:arr) {
			System.out.println(e);
		}
		
		

	}

}
