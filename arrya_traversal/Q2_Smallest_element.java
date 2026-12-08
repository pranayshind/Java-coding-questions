package arrya_traversal;

import java.util.Arrays;

public class Q2_Smallest_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 5, 6, 7, 8 }; // output:4
		
		
		int min = Integer.MAX_VALUE;
	
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
			
		}
		
		
		System.out.println(min);
		
		//or
		Arrays.sort(arr);
		System.out.println(arr[0]);

	}

}
