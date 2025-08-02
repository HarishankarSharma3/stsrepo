package codeWithHarry.stringOcc;

import java.util.Arrays;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringOcc {
public static void main(String[] args) {
	String s="aaabbbcccdddeeerr";
	
	Map<String, Long> collect = Arrays.stream(s.split(""))
			.collect(Collectors.groupingBy
					(Function.identity(),Collectors.counting()));
            System.out.println("OutPut"+collect);
	
}}
