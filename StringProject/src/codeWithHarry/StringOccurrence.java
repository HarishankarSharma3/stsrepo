package codeWithHarry;

import java.util.HashMap;
import java.util.Map;

public class StringOccurrence {
    public static void main(String[] args) {
        String[] words = {"apple", "orange", "banana", "apple", "orange", "banana", "apple"};

        Map<String, Integer> wordCountMap = new HashMap<>();

        for (String word : words) {
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }
}

