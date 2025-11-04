package collections;

import java.util.ArrayList;

public class ListOfCars2 {
	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add(new Car("Swift",800000));
		list.add(new Car("Duster",1200000));
		list.add(new Car("City",1500000));
		list.add(new Car("Nano",200000));
		
		System.out.println(list);
		list.sort((o1,o2)->{
			Car c1=(Car)o1;
			Car c2=(Car)o2;
			if(c1.price==c2.price) {
				return 0;
			}else if(c1.price>c2.price) {
				return 1;
			}else
				return -1;
		});
		System.out.println(list);
		
		list.sort((o1,o2)->{
			Car c1=(Car)o1;
			Car c2=(Car)o2;
			return c1.name.compareTo(c2.name);
		});
		System.out.println(list);
	}
}