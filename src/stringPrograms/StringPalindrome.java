package stringPrograms;

public class StringPalindrome {
	public static void main(String[] args) {
		String s="Level";//leveL
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("Palindrome");
		}else
			System.out.println("Not a palindrome");
	}
}
