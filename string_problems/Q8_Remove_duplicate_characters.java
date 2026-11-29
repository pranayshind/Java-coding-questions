package string_problems;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;


public class Q8_Remove_duplicate_characters {
//	1. Traverse the string character by character.
//	2. Check whether the character has already appeared.
//	3. If it has not appeared, add it to the result.
//	4. If it has appeared, skip it.
//	We can use a LinkedHashSet.
    public static void main(String[] args) {
        
    	Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
       Set<Character> uniqueChar = new LinkedHashSet<>();
       
       for(char c : input.toLowerCase().toCharArray()) {
    	   uniqueChar.add(c);
       }
       
       StringBuilder sb  = new StringBuilder();
       
       for(char c: uniqueChar) {
    	   sb.append(c);
       }
       
       System.out.println(sb.toString());
        
        
     
        
        		
    }
   
}
