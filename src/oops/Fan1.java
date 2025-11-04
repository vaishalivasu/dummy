package oops;

public class Fan1 {
	String company = "Philips";
}

class Fan2 extends Fan1 {
	String company = "Havels";

	public void display() {
		System.out.println(company);//Havels
		System.out.println(super.company);//Philips
	}
}