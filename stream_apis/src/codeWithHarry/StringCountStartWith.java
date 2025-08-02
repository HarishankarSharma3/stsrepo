package codeWithHarry;

import java.util.List;

//Count how many strings start with "A"
public class StringCountStartWith {
public static void main(String[] args) {
	List<String> names = List.of("Alice", "Arnold", "Bob", "Charlie", 
			"Andrew");
		 long count = names.stream()
			.filter(name -> name.startsWith("A"))
			.count();
			System.out.println(count);
	
}
}
