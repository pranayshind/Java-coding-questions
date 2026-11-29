package number_Problems;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q10_Armstrong_in_range {
	
//	For each number:
//		1. Count its digits.
//		2. Extract each digit using % 10.
//		3. Raise each digit to the power of the total digits.
//		4. Calculate their sum.
//		5. Compare the sum with the original number.
//		6. If equal, print the number.

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();

		
		for (int i = 0; i <= input; i++) {
			
			int input1 = i;
			int length = 0;
			while (input1 > 0) {
				length++;
				input1 = input1 / 10;
				
				
			}
//			System.out.println(length);

			int input2 = i;
			int sum = 0;
			while (input2 > 0) {
				int temp = input2 % 10;
				sum = (int) (sum + Math.pow(temp, length));
				input2 = input2 / 10;
			}
//			System.out.println(sum);

			if (sum == i) {
				System.out.println(i+" ");
			}

		}
		
		

	}

}
