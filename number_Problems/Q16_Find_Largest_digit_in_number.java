package number_Problems;
import java.util.Scanner;

public class Q16_Find_Largest_digit_in_number {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int input = in.nextInt();

		if (input <= 0) {
			System.out.println("enter valid number");
		} else {

			int min = Integer.MIN_VALUE;
			while (input > 0) {
				int temp = input % 10;
				if (temp > min) {
					min = temp;
				}
				input = input / 10;
			}

			System.out.println(min);

		}

	}

}
