package Array_Questions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public abstract class Q5_Find_missing_number_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 3, 5, 6, 7, 8 }; // output:4
		
		//1:bruteforce
		int n = arr.length;
		for (int i = 1; i <= n; i++) {
			boolean flag = false;

			for (int j = 0; j <= arr.length - 1; j++) {

				if (arr[j] != i) {
					flag = true;
					System.out.println(arr[j]);
					break;

				}

				if (flag == false) {
					System.out.println("No missing element");
				}
			}
		}
		
		

	}

}
