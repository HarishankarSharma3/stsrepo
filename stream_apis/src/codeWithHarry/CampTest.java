package codeWithHarry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CampTest {

	public static void main(String[] args) {
	List<String> list=new ArrayList<String>();
	list.add("Pawan");
	list.add("Vivek");
	list.add("Vinay");
	list.add("Raja");
	list.add("Bablu");
	list.add("Ram");
	
	Collections.sort(list);
	list.forEach(System.out::println);
	}
}
