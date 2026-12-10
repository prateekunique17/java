package day11_java;

import java.util.Comparator;
public class NameFilter implements Comparator<student> {
	public int compare(student o1,student o2) {
		return o1.getName().compareTo(o2.getName());
	}

	

}
