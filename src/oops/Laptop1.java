package oops;

public class Laptop1 {
	int ram;
	int rom;
	
	Laptop1(int ram,int rom){
		this.ram=ram;
		this.rom=rom;
	}
}

class Laptop2 extends Laptop1
{
	double graphicCard;
	
	Laptop2(int ram,int rom,double graphicCard){
		super(ram,rom);
		this.graphicCard=graphicCard;
	}
}
