package collections;

import java.util.Arrays;
import java.util.List;

public class ConvertArrayToList {
	public static void main(String[] args) {
		Integer[] a= {1,2,3,4,5};
		List list=Arrays.asList(a);
		list.indexOf(1);
		list.lastIndexOf(1);
	}
}
