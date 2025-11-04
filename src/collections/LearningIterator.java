package collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class LearningIterator {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("Selenium");
		list.add("Apache POI");
		list.add("GitHub");
		list.add("TestNG");
		list.add("Jenkins");
		list.add("Maven");
		
//		Iterator itr = list.iterator();
//		
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
		
		ListIterator listItr=list.listIterator();
		while(listItr.hasNext()) {
			System.out.println(listItr.next());
		}
		System.out.println("===============");
		while(listItr.hasPrevious()) {
			System.out.println(listItr.previous());
		}
		System.out.println("===============");
		//access maven through next method
		ListIterator listItr1 = list.listIterator(5);
		System.out.println(listItr1.next());
		System.out.println("===============");
		//access maven in reverse direction
		ListIterator listItr2 = list.listIterator(6);
		System.out.println(listItr2.previous());
	}
}
