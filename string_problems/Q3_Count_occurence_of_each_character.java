package string_problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q3_Count_occurence_of_each_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        //initialiaze empty map , as map  doesnt allow duplicate keys
        Map<Character, Integer> countOfChar = new HashMap<>();
        
        //iterate over converted char array from string
        for(char ch:input.toCharArray()) {
        	//if char alreayd present inside map then increase value by 1
        	if (countOfChar.containsKey(ch)) {
        		countOfChar.put(ch, countOfChar.get(ch)+1); // instead of if block we can use countofchar.put(ch , countofchar.getOrDefault(ch,0)+1)
        	}
        	//else set to 1
        	else {
        		countOfChar.put(ch, 1);
        	}
        }
        
        //now iterate over count of char array
        countOfChar.forEach((k,v) -> {
        	System.out.println(k+" : "+v);
        	}
        );

	}

}
