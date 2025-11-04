package oops;

public class Pen {
	String color="Blue";

	public void penColor() {
		String color="Red";
		System.out.println(color);
		System.out.println(this.color);
	}
	
	Pen(String color){
		this.color=color;
	}
}
/*
 * this is a non static variable
 * it holds the ref of object currently in use
 * Whenever there is a local variable and a global variable with same name
 * we use this to access non static variable
*/