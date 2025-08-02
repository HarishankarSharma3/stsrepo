package com.CodeWithHarry.methodsOfStream;

import java.util.List;
import java.util.stream.Collectors;


public class Methods {
public static void main(String[] args) {
	//filter(predicate)
	//boolean value function
	//e->e>10
	//Map(function)
	//each elements operation
	List<String> names=List.of("Pawan","Amit","Ankit","Shankar","Raju");
List<String> newList = names.stream().filter(e ->e.startsWith("A")).collect(Collectors.toList());
System.out.println(newList);

//for each
names.stream().forEach(e->{
	System.out.println(e);
});

List<Integer> nubers=List.of(75,5,89,65,6,2,4,7);

List<Integer> newNo = nubers.stream().map(i->i*i).collect(Collectors.toList());
System.out.println("Squr-"+newNo);

nubers.stream().forEach(e->{
	System.out.println("forEach"+e);
	
	//sorted
	
	//nubers.stream().sorted().forEach(System.out::println);
	Integer newmin = nubers.stream().min((x,y)->x.compareTo(y)).get();
	System.out.println("newmin"+newmin);
	//max
	
	Integer newmin1 = nubers.stream().max((x,y)->x.compareTo(y)).get();
	System.out.println("newmin1"+newmin1);
});

}
}
