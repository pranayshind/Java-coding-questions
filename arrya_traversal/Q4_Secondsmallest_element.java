package arrya_traversal;

import java.util.Arrays;

public class Q4_Secondsmallest_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, 10, 20, 30};
		
		
		int min = Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
	
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]<min) {
				secondSmallest = min;
				min = arr[i];
			}
			else if( arr[i] < secondSmallest && arr[i]>min) {
				secondSmallest = arr[i];
			}
			
		}
		
		
		System.out.println(secondSmallest);
		
		

	}

}
