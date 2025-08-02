package com.CodeWithHarry.test;

import java.util.List;

public class MainnCl {
	public static void main(String[] args) {
		List<String> names = List.of("Harry shankar","Raju","Pawan","Amit","Ajay");
		names.stream().forEach(e->{
			System.out.println(e);
		});
		List<Integer> nubr = List.of(2,4,5,7,8,4,32,22,66,77,99,9);
		nubr.stream().forEach(e->{
			System.out.println(e);
			
		});
		Integer minnn = nubr.stream().min((x,y)->x.compareTo(y)).get();
		System.out.println("minnn-"+minnn);
		Integer maxx = nubr.stream().max((x,y)->x.compareTo(y)).get();
		System.out.println("maxx-"+maxx);
		
		
	}

}
