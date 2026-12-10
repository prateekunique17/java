package day5_java;

public class Bike {
	private String model;
	private int engine;
	
	Bike(String model,int engine){
		this.model=model;
		this.engine=engine;
	}
	String getmodel() {
		return model;
	}
	int getEngine(){
		return engine;
	}
}
