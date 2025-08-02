package codeWithHarry;

import java.util.List;
import java.util.stream.Collectors;

//Given a list of integers, return a list of only even numbers.
//List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
public class Evn {
	public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 7, 5, 8, 6, 4);
        int target = 10;

        List<List<Integer>> pairs = nums.stream()
            .flatMap(i -> nums.stream()
                .filter(j -> i < j && i + j == target)
                .map(j -> List.of(i, j)))
            .collect(Collectors.toList());

        System.out.println(pairs);  // Output: [[2, 8], [3, 7], [4, 6]]
    }
	
}