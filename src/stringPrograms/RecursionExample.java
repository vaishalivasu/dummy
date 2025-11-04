
package stringPrograms;

public class RecursionExample {
	public static void main(String[] args) {
	add(3,4);
	}
	
	public static void add(int a,int b) {
		System.out.println(a+b);
		add(4,5);
	}
}
