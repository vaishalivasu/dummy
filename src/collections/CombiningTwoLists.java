package collections;

import java.util.ArrayList;

public class CombiningTwoLists {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("PHP");
		list.add("Java");
		list.add("SQL");
		list.add("C#");
		
		ArrayList list1=new ArrayList();
		list1.add("Selenium");
		list1.add("API");
		list1.add("JS");
		list1.add("RestAssured");
		
		list.addAll(list1);
		System.out.println(list);
	}
}
