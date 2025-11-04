package collections;

import java.util.ArrayList;

public class LearningForEach {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("Tanuja");
		list.add("VijayLakshmi");
		list.add("Vaishali");
		list.add("Neha");
		
		for(Object o:list) {
			System.out.println(o);
		}
	}
}
