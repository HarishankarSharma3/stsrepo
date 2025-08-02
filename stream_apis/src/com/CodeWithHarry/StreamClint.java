package com.CodeWithHarry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamClint {
	public static void main(String[] args) {
		//create a list and filter all even nubmer from list
		List<Integer>list=List.of(22, 45, 7 , 78, 80, 2, 9, 13, 11, 44); 
		
		List<Integer> list1=new ArrayList<>();
		 list1.add(17);
		 list1.add(67);
		 list1.add(7);
		 list1.add(6);
		 list1.add(13);
		 list1.add(65);
		 
		 List<Integer> list2 = Arrays.asList(565,515,89,48,599,77);
		
		 //list1
		 //without stream
			/*
			 * List<Integer> listEvent=new ArrayList<>(); for(Integer i:list) { if(i%2==0) {
			 * listEvent.add(i); } } System.out.println(list);
			 * System.out.println(listEvent);
			 */
		 //using stream 
			/*
			 * Stream<Integer> stream = list.stream();
			 * 
			 * List<Integer> newList =
			 * stream.filter(i->i%2==0).collect(Collectors.toList());
			 * System.out.println(newList);
			 */
//		 List<Integer> newList = list1.stream().filter(i->i%2==0).collect(Collectors.toList());
//		 System.out.println(newList);
			/*
			 * List<Integer> newsList = list.stream().filter(i->
			 * i>20).collect(Collectors.toList()); System.out.println(newsList);
			 */
		 System.out.println(list.stream().filter(i -> i > 20).toList());
	}

}
