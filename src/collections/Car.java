package collections;

public class Car {
	String name;
	double price;

	Car(){
		
	}
	
	Car(String name,double price){
		this.price=price;
		this.name=name;
	}
	
	public String toString() {
		return name+" "+price;
	}
}
