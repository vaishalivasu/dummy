package collections;

import java.util.ArrayList;

public class AddAnElementAtAnIndex {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("ERP");
		list.add("Banking");
		list.add("E-commerce");
		list.add("CRM");
		
		System.out.println(list);
		list.add(0,"HRMS");
		System.out.println(list);
	}
}
