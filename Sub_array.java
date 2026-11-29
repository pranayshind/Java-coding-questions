
// Input_arr => {10,2,-2,-20,10}
// output = 3
// Explaination = 1)index 0 to 3 2)index 1 to 4 3)index 3 to 4 chi sum 3 yete

import java.util.Scanner;

public class Sub_array{

    public static int findSubArray(int[] arr, int n, int target){
        int count=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum=sum+arr[j];
                if(sum==target){
                    count=count+1;
                }
            }
        }
        if(count>0){
            return count;
        }
        else{
            return -1;
        }
    }


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int t =  in.nextInt(); //take input for no. of test cases
        for(int i=0;i<t;i++){
            int n=in.nextInt(); //size of an array
            int[] arr = new int[n];
            // Input array elements
            for(int j=0;j<n;j++){
                arr[j]=in.nextInt(); 
            }

            //input target
            int target=in.nextInt();

           int op =findSubArray(arr,n,target);
           System.out.println(op);





        }

    
    }


}
