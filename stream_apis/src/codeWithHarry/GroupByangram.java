package codeWithHarry;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Given a list of strings, group them by anagram sets
public class GroupByangram {

	public static void main(String[] args) {
		List<String> words = List.of
    ("listen", "silent", "enlist", "rat","tar", "art","tenlsi");
 Map<String, List<String>> anagramGroups = words.stream()
				.collect(Collectors.groupingBy( 
				word -> word.chars()
				.sorted()
				.mapToObj(c -> String.valueOf((char)c))
				.collect(Collectors.joining())
				));
		System.out.println(anagramGroups);		
	}
	
}
