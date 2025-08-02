package com.CodeWithHarry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamObj {
public static void main(String[] args) {
	//stream API- Collection process
	//Collectio group of object

	String [] names= {"harry,","Pankaj","Sugreev","Ankit"};
	Stream<String> stream1 = Stream.of(names);
    stream1.forEach(e -> {
    	System.out.println(e);
    });
//3
    Stream<Object> streambuildr  = Stream.builder().build();
IntStream stream = Arrays.stream(new int [] {4,554,47,99,5,66,55,});
stream.forEach(e ->{
	System.out. println(e);
});

//5. list  set how can obj call

List<Integer> list1=new ArrayList<>();
list1.add(17);
list1.add(67);
list1.add(7);
list1.add(6);
list1.add(13);
list1.add(65);

Stream<Integer> stream2 = list1.stream();
stream2.forEach(e -> {
	System.out.println("stream--"
			+ ""+e);
});

// min 

Integer min = list1.stream().min(Integer::compare).orElse(null);

System.out.println("Minimum value: " + min);

// max

Integer mix = list1.stream().max(Integer::compare).orElse(null);

System.out.println("Maximum value: " + mix);
//update
List<Integer> updatedList = list1.stream()
.map(num -> num == 67 ? 100 : num)  // Replace 67 with 100
.collect(Collectors.toList());

System.out.println("Updated list: " + updatedList);


}
}
 