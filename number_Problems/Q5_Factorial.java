package number_Problems;
import java.util.Scanner;

public class Q5_Factorial {
//	3. Algorithm in simple English
//	1. Take an integer N.
//	2. Initialize factorial = 1.
//	3. Start a loop from 1 to N.
//	4. Multiply the current factorial by the loop variable.
//	5. Store the updated result in factorial.
//	6. After the loop completes, print the result.
	
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();  
        int output = 1;
        for(int i=2;i<=input;i++) {
        	output=output*i;
        	
        	}
        System.out.println(output);
        

    }
}
