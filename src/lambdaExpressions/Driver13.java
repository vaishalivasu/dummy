package lambdaExpressions;

public class Driver13 {
	public static void main(String[] args) {
		I3 i3=(a,b)->{
			return a+b;
		};
		System.out.println(i3.add(1, 2));
	}
}
