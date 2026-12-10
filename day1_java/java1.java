package day1_java;

public class java1 {

	private int length;
	private int breadth;
	private int height;
	
	java1(){
		length=0;
		breadth=0;
		height=0;
		
	}
	java1(int length,int breadth,int height){
		this.length=length;
		this.breadth=breadth;
		this.height=height;
	}
	java1(java1 j2){
		this.length=j2.length;
		this.breadth=j2.breadth;
		this.height=j2.height;
	}
	int getlength() {
		return length;
	}
	int getbreadth() {
		return breadth;
	}
	int getheight() {
		return height;
	}
	long calculatevolume() {
		return (long)length*breadth*height;
	}
	
}
