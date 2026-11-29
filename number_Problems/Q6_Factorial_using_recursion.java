package number_Problems;
import java.util.Scanner;

public class Q6_Factorial_using_recursion {
//	Create a method called factorial().
//	Pass an integer N.
//	Check whether N is 0 or 1.
//	If yes, return 1.
//	Otherwise, multiply N by the factorial of N-1.
//	Continue until the base condition is reached.
//	Return the final result.
	
	public static int factorial(int input) {
		//base condition
		if(input ==0 || input ==1) {
			return 1;
		}
		
		return input*factorial(input-1);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        System.out.println(factorial(input));
        
        

	}

}
