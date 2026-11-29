package string_problems;
import java.util.Scanner;

public class Q1_Reverse_String {
    public static void main(String[] args) {
    	
    	
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        String temp = "";
        for(int i=input.length()-1;i>=0;i--) {
        	temp = temp+ input.charAt(i);
        }
        System.out.println(temp);
        
        //or
        StringBuilder sb = new StringBuilder(input);
        sb.reverse();
        System.out.println(sb.toString());
        
        
      
    }
      
}