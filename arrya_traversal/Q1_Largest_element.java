package arrya_traversal;

import java.util.Arrays;

public class Q1_Largest_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 5, 6, 7, 8 }; // output:4
		
		
		int max = Integer.MIN_VALUE;
	
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
		}
		
		
		System.out.println(max);
		
		//or
		Arrays.sort(arr);
		System.out.println(arr[arr.length-1]);
	

	}

}
