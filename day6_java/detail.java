package day6_java;

public class detail {
	private int price;
	private Teacher Model;
	
	detail(int price,Teacher Model){
		this.price=price;
		this.Model=Model;
	}
	
	int getprice() {
		return price;
	}
	
	Teacher getModel() {
		return Model;
	}

}
