package codeWithHarry;

import java.util.List;

//	Find the sum of squares of numbers in a list.
public class SqureA {
public static void main(String[] args) {
	List<Integer> numbers = List.of(1, 2, 3, 4);

	int sumOfSquares = numbers.stream()
	.map(n -> n * n)
	.reduce(0, Integer::sum);
	System.out.println(sumOfSquares);
}
	
}
