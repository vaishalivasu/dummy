package collections;

import java.util.ArrayList;

public class UpdateList {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("Eat");
		list.add("Sleep");
		list.add("Repeat");
		
		System.out.println(list);
		list.set(0, "I ate");
		System.out.println(list);
	}
}
