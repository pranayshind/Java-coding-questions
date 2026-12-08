package Array_Questions;

import java.util.Scanner;

public abstract class Q1_Second_largest_element_in_Array {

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
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		boolean foundSecond=false;
		for(int i=0;i<n;i++) {
			if(arr[i]>largest) {
				secondLargest = largest;
				largest = arr[i];
				
			}
			else if(arr[i]<largest && arr[i]>secondLargest) {
				secondLargest=arr[i];
				foundSecond = true;
			}
		}
		
		if(foundSecond) {
		System.out.println(secondLargest);
		}
		else {
			System.out.println("No secondlargest present");
		}
	}

}
