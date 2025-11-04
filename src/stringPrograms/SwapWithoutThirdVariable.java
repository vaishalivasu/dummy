package stringPrograms;

public class SwapWithoutThirdVariable {
	public static void main(String[] args) {
		String s="Rama";
		String s1="Laxman";//6
		
		System.out.println("=====Before swapping======");
		System.out.println(s);
		System.out.println(s1);
		
		s=s+s1;//10
		s1=s.substring(0,s.length()-s1.length());
		s=s.substring(s1.length());
		
		System.out.println("=====After swapping======");
		System.out.println(s);
		System.out.println(s1);
		
	}
}
