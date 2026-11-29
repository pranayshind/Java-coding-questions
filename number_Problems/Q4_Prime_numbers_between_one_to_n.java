package number_Problems;
import java.util.Scanner;

public class Q4_Prime_numbers_between_one_to_n {
	
//	Outer loop:
//		•	Start from 2.
//		•	Iterate until N.
//		Inner loop:
//		•	Start divisor checking from 2.
//		•	Check divisibility until square root of the current number.
//		•	If divisible, the number is not prime.
//		•	If no divisor is found, the number is prime.

	public static boolean isPrime(int input) {
		if (input <= 1) {
			return false;
		} 
		else {
			boolean flag = true;
			for (int i = 2; i <= Math.sqrt(input); i++) {
				if (input % i == 0) {
					flag = false;
					break;
				}
			}

			if (flag) {
				return true;			} 
			else {
				return false;
			}

		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		if(input <=1) {
			System.out.println("no prime nummbers, enter valid number");
		}
		for(int i=2;i<=input;i++) {
			
			if(isPrime(i)) {
				System.out.println(i+" ");
				
			}
		}
		
		

	}

}
