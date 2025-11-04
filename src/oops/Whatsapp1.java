package oops;

public class Whatsapp1 {
	public void videoCall() {
		System.out.println("2 people");
	}
}

class Whatsapp2 extends Whatsapp1 {
	public void videoCall() {
		System.out.println("6 people");
	}
}

class Main {
	public static void main(String[] args) {
		Whatsapp1 whatsapp1=new Whatsapp1();
		whatsapp1.videoCall();
		Whatsapp2 whatsapp2=new Whatsapp2();
		whatsapp2.videoCall();
		Whatsapp1 whatsapp12=new Whatsapp2();
		whatsapp12.videoCall();
	}
}