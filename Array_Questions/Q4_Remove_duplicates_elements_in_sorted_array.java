package Array_Questions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public abstract class Q4_Remove_duplicates_elements_in_sorted_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        int[] arr = {10, 10, 20, 20, 30, 40, 40};
        
        //two pointer approach
        
//      set one pointer at index 0
        int i=0;
        //other pointer start from index 1
        for(int j=1;j<arr.length;j++) {
        	//if elemnts not eqal then  increment the counter and swap and if its equal then skip
        	if(arr[i]!=arr[j]) {
        		i++;
        		arr[i] = arr[j];
        	}
        }
        
        //i=0 ; j=1; array after first iteration-> 10!=10 is false , so skip no modification in array ->{10, 10, 20, 20, 30, 40, 40}; 
        //i=0 ; j=2; array after second iteration-> 10!=20 is true , so i=1, ->arr[1]=20 -> {10, 20, 20, 30, 40, 40}; 
      //i=1 ; j=3; array after third iteration -> 20!=30 is true, so i=2 -> arr[2] =30 -> {10, 20, 30, 30, 40, 40}; 
      //i=2 ; j=4; array after fourth  iteration->30!=40 is true ,so  i=3 -> arr[3] =40 -> {10, 20, 30, 40, 40, 40}; 
        //i=3 ; j=5; array after fifth  iteration->arr[i]!=arr[j] is false , so skip no modification in array ->{10, 20, 30, 40, 40, 40}; 
         
        
        //now the i is the index till we can print unique elements
        int uniqueCount =i+1;
//        Arrays.copyOf(arr, uniqueCount)
//        This method creates a new array by copying only the specified number of elements from the original array.(index =3 and elements 4)
        System.out.println(Arrays.toString(Arrays.copyOf(arr, uniqueCount)));
        
        
		
	
		
		
	}

}
