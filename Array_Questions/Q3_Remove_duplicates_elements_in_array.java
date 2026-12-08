package Array_Questions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public abstract class Q3_Remove_duplicates_elements_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in =  new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = in.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements: ");
		for(int i=0;i<n;i++) {
			arr[i] = in.nextInt();
		}
		
		//approach1
		HashSet<Integer> set = new LinkedHashSet<>();
		for(int i=0;i<n;i++) {
			set.add(arr[i]);
		}
		
		System.out.println(set);
		
	
		
		
	}

}
