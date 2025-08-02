package codeWithHarry.stringOcc;

import java.util.HashMap;
import java.util.Map;

public class OccuranceString {

	public static void main(String[] args) {
		String abc = "aabbbacccb";//a3b4c3
		char[] ch= abc.toCharArray();
		Map<Character, Integer> map = new HashMap<>();

		for(char c : ch) {
			if(map.containsKey(c)) {
				map.put(c, map.getOrDefault(c, 0) +1);
			} else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
	}

}
