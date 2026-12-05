package string_problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Q14_Find_duplicate_words_in_sentence {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();

		String[] strArray = input.split("\\s+");

		Map<String, Integer> map = new HashMap<>();

		for (String word : strArray) {
			map.put(word, map.getOrDefault(word, 0) + 1);
		}

		map.forEach((k, v) -> {
			if (v > 1) {
				System.out.println(k);
			}
		});
		
		//or
		for(Map.Entry<String, Integer> entry : map.entrySet() ) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey());
			}
		}

	}

}