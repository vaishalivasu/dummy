package stringPrograms;

import java.util.LinkedHashSet;

public class RemoveDuplicate {
	public static void main(String[] args) {
		String s="aaabbabcd";
		LinkedHashSet set=new LinkedHashSet();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			set.add(ch);
		}
		System.out.println(set);
//		for(Object o:set) {
//			System.out.print(o);
//		}
	}
}
