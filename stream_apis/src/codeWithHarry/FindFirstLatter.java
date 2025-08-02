package codeWithHarry;

import java.util.List;
import java.util.Optional;

//Find the first string that starts with letter "C".
public class FindFirstLatter {
public static void main(String[] args) {
	
	List<String> names = List.of("Ram","Shyam","Mohan","Aman","Harry");
	Optional<String> first = names.stream()
	.filter(name -> name
    .startsWith("R"))
	.findFirst();
	first.ifPresent(System.out::println);
	

}
}
