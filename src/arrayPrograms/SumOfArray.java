package arrayPrograms;

import java.util.Arrays;

public class SumOfArray {
	public static void main(String[] args) {
		int[] a= {1,2,3,4};
		int[] b= {3,4,5,6,6};
		int cLength=Math.max(a.length, b.length);
		int[] sum=new int[cLength];
		for(int i=0;i<sum.length;i++) {
			if(i<a.length) {
				sum[i]+=a[i];
			}
			if(i<b.length) {
				sum[i]+=b[i];
			}
		}
		System.out.println(Arrays.toString(sum));
	}
}
