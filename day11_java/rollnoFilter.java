package day11_java;

import java.util.*;
public class rollnoFilter implements Comparator<student>{
	public int compare(student o1,student o2) {
		if(o1.getRoll()==o2.getRoll()) {
			return 0;
		}
		else if(o1.getRoll()>o2.getRoll()) {
			return -1;
		}
		else {
			return 1;
		}
	}
}
