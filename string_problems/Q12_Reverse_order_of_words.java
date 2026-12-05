package string_problems;
import java.util.Arrays;
import java.util.Scanner;

/*
1.	Split the sentence into individual words.
2.	Traverse the words array from the last index to the first.
3.	Append each word to the result.
For this problem, we can use split() and StringBuilder
*/

/*String str = "Java is a programming language"; o/p= language programming a is Java*/
public class Q12_Reverse_order_of_words {
    public static void main(String[] args) {
//    	Why \\s+?
//    			- \\s matches whitespace.
//    			- + matches one or more whitespace characters.
//    			It handles multiple spaces, tabs and line breaks.
    	
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
       String[] stringArray = input.split("\\s+");
       System.out.println(Arrays.toString(stringArray));
       
       
       StringBuilder sb = new StringBuilder();
       for(int i=stringArray.length-1;i>=0;i--) {
    	   sb.append(stringArray[i]+" ");
    	   
    	   
       }
       
       System.out.println(sb.toString().trim());
        
        
        
        
        
      
    }
      
}