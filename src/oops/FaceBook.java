package oops;

public abstract class FaceBook {
	abstract public void send();
}

class FaceBookImp extends FaceBook {
	public void send() {
		System.out.println("Message sent");
	}
}