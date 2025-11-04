package stringPrograms;

public class ReverseWithoutVariable {
	public static void main(String[] args) {
		String s="Nisha";
		//iterate over string
		for(int i=s.length()-1;i>=0;i--) {
			System.out.print(s.charAt(i));
		}
	}
}
