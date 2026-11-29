package string_problems;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;

public class Q5_Duplicate_charcters {

//	Iterate through each character.
//	Store the character and its count in HashMap.
//	If the character already exists, increase its count.
//	After processing the string, iterate through the map.
//	Print characters whose frequency is greater than 1.
    public static void main(String[] args) {
        
    	Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        Map<Character,Integer> charMap = new HashMap<>();
        
        for(char ch: input.toLowerCase().toCharArray()) {
        	charMap.put(ch, charMap.getOrDefault(ch, 0)+1);  //if char present then +1 else default char
        }
        
        charMap.forEach((k,v)->{
        	if(v>1) {
        		System.out.println(k);
        	}
        });
    }
    
}
