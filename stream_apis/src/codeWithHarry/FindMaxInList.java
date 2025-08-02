package codeWithHarry;

import java.util.List;
import java.util.Optional;

//Find the maximum number in a list.
public class FindMaxInList {
public static void main(String[] args) {
	List<Integer> numbers = List.of(10, 20, 5, 80, 30);
    Optional<Integer> maxNumber = numbers.stream()
	.max(Integer::compare);
	maxNumber.ifPresent(System.out::println);
}
}
