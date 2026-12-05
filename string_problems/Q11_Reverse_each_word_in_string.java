package string_problems;
import java.util.Arrays;
import java.util.Scanner;

public class Q11_Reverse_each_word_in_string {
    public static void main(String[] args) {
    	
    	
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        //stroe each word in string array
        String[] strArray = input.split(" ");


        //initialize stringbuilder
        StringBuilder sb = new StringBuilder();
        
        //iterate over string array
        for(String words :  strArray) {
        	String s = new StringBuilder(words).reverse().toString();
        	
        	sb.append(s).append(" ");
        
        	
        }
        
        System.out.println(sb.toString().trim());
        
        
        
        
        
      
    }
      
}