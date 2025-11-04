package stringPrograms;

public class ReverseEachWord {
	public static void main(String[] args) {
		String s="Welcome to the programming world";
		//emocleW ot eht gnimmargorp dlrow
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++) {
			String s1=str[i];
			StringBuilder builder=new StringBuilder(s1);
			System.out.print(builder.reverse()+" ");
		}
	}
}


/*
 * split->
 * 
 * 
 */
