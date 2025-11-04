package collections;

public class Cars implements Comparable{
	String name;
	double price;

	Cars(){
		
	}
	
	Cars(String name,double price){
		this.price=price;
		this.name=name;
	}
	
	public String toString() {
		return name+" "+price;
	}
	
	public int compareTo(Object o) {
		Cars c1=(Cars)o;
//		if(this.price==c1.price) {
//			return 0;
//		}else if(this.price>c1.price){
//			return 1;
//		}else
//			return -1;
		return this.name.compareTo(c1.name);
	}
}
