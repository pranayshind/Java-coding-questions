package Array_Questions;

import java.util.HashMap;
import java.util.Scanner;

public abstract class Q2_Find_duplicates_elements_in_array {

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
		HashMap<Integer,Integer> map = new HashMap<>();
		for(int i=0;i<n;i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		
		map.forEach((k,v)->{
			if(v>1) {
			System.out.println(k);
			}
		});
	}

}
