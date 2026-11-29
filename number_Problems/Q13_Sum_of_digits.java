package number_Problems;
import java.util.Scanner;

public class Q13_Sum_of_digits {
	/*initialize sum = 0.
			Extract the last digit and store in temp.
			Add it to the sum.
			Remove the last digit.
			Repeat until the number becomes zero.
			*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in = new Scanner(System.in);
		int input = in.nextInt();
		
		int sum =0;
		while(input>0) {
			int temp = input%10;
			sum = sum + temp;
			input =input/10;
			
		}
		
		System.out.println(sum);
		
		
		

	}

}
