package number_Problems;
import java.util.Scanner;

public class Q11_Perfect_Number {
	/*A perfect number is a positive integer that is 
	equal to the sum of its proper positive divisors (all of its positive divisors excluding the number itself).
	6 :Proper divisors: $1, 2, 3$Sum: $1 + 2 + 3 = 6$
	*/
	
//	
//	Start with sum = 0.
//			Iterate from 1 to number / 2.
//			Check whether the number is perfectly divisible by i.
//			If number % i == 0, add i to the sum.
//			Finally, compare the sum with the original number.
//	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		int sum =0;
		for(int i=1;i<=input/2;i++) {
			if(input%i==0) {
				sum = sum +i;
			}
			
		}
		
		if(sum == input) {
			System.out.println(input + " is perfect number");
		}
		else {
			System.out.println("not perfect number");
		}
		
		


	}

}
