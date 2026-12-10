package day4_java;

public class Doctor {
	private String Drname;
	private String specilization;
	
	Doctor(String Drname,String specilization){
		this.Drname=Drname;
		this.specilization=specilization;
		
	}
	
	
	String getDrname() {
		return Drname;
	}
	String getSpecilization() {
		return specilization;
	}

}
