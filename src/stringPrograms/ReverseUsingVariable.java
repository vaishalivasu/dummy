package stringPrograms;

public class ReverseUsingVariable {
	public static void main(String[] args) {
		String s="Ramesh";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
	}
}
/*
"" 
""+h=h
h+s=hs
hs+e=hse
hse+m=hsem
hsem+a=hsema
hsema+R=hsemaR
*/