package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ListOfCars {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add(new Cars("Swift",800000));
		list.add(new Cars("Duster",1200000));
		list.add(new Cars("City",1500000));
		list.add(new Cars("Nano",200000));
		
		System.out.println(list);
		
		Collections.sort(list);
		System.out.println(list);
		
	}
}
