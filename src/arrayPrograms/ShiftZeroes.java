package arrayPrograms;

import java.util.Arrays;

public class ShiftZeroes {
	public static void main(String[] args) {
		int[] a= {2,3,0,5,0,1,0};
		int[] res=new int[a.length];
		int index=res.length-1;
		for(int i=a.length-1;i>=0;i--) {
			if(a[i]!=0) {
			res[index--]=a[i];
			}
		}
		System.out.println(Arrays.toString(res));
	}
}
