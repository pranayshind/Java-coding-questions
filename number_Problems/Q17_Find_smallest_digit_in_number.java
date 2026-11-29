package number_Problems;
import java.util.Scanner;

public class Q17_Find_smallest_digit_in_number {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int input = in.nextInt();

		if (input <= 0) {
			System.out.println("enter valid number");
		} else {

			int max = Integer.MAX_VALUE;
			while (input > 0) {
				int temp = input % 10;
				if (temp < max) {
					max = temp;
				}
				input = input / 10;
			}

			System.out.println(max);

		}

	}

}
