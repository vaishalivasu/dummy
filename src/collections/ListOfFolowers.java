package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ListOfFolowers {
	public static void main(String[] args) {
		ArrayList<String> list=new ArrayList();
		list.add("Lily");
		list.add("Lotus");
		list.add("Brahma Lotus");
		list.add("Sunflower");
		
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		Collections.reverse(list);
		System.out.println(list);
		Collections.shuffle(list);
		System.out.println(list);
	}
}
