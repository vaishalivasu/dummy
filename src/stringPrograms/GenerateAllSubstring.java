package stringPrograms;

public class GenerateAllSubstring {
	public static void main(String[] args) {
		String s="sum";//su sum um
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				s.substring(i,j);
			}
		}
	}
}
