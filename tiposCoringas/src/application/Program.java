package application;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {

		
		List<Integer> myInts = new ArrayList<Integer>();
		myInts.add(5);
		myInts.add(2);
		myInts.add(10);
		
		printList(myInts);
	}

	public static void printList(List<?> list) {
		for (Object obj : list) {
			System.out.println(obj);
		}
	}
	
	
	
	
	
}
