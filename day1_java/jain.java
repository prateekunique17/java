package day1_java;

public class jain {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		java1 j1=new java1();
		java1 j1=new java1(10,20,30);
//		System.out.println(j1.calculatevolume());
//		System.out.println(j1.getlength());
//		System.out.println(j1.getbreadth());
//		System.out.println(j1.getheight());
		java1 j2=new java1(j1);
		System.out.println(j1.calculatevolume());
		System.out.println(j1.getlength());
		System.out.println(j1.getbreadth());
		System.out.println(j1.getheight());
	}
}
