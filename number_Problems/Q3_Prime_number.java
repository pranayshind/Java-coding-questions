package number_Problems;
import java.util.Scanner;

public class Q3_Prime_number {
//	1.	Take an integer as input.
//	2.	If the number is less than or equal to 1, return not prime.
//	3.	Start a loop from 2.
//	4.	Check whether the number is divisible by the current loop value.
//	5.	If number % i == 0, return not prime.
//	6.	If no divisor is found, return prime.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		// iterate fromm 2 to sqrt of input number

		if (input <= 1) {
			System.out.println(input + " is  not prime");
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
				System.out.println(input + " is  prime");
			} else {
				System.out.println(input + " is  not prime");
			}

		}
	}
}
