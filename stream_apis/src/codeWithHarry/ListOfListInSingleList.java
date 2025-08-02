package codeWithHarry;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

//Convert a list of lists into a single list.
public class ListOfListInSingleList {
public static void main(String[] args) {
	
	List<List<String>> nestedList = List.of( 
	List.of("a", "b"),
	List.of("c", "d"),
	List.of("e", "f")
	);
	 List<String> flatList = nestedList.stream()
	.flatMap(Collection::stream)
	.collect(Collectors.toList());
	System.out.println(flatList); 
}
}
