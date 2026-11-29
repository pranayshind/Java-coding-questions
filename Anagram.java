import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Anagram {
    
    public static void main(String[] args) {
        
        String str1= "silent";
        String str2 = "listen";
    
       char[] arr1 = str1.toCharArray();
       System.out.println(arr1);
       char[] arr2 = str2.toCharArray();
       System.out.println(arr2);

       Arrays.sort(arr1);
       System.out.println(arr1);
       Arrays.sort(arr2);
       System.out.println(arr2);

       if (Arrays.equals(arr1, arr2)) {
        System.out.println("anagram");
       }
       else{
        System.out.println("not anagram");
       }
    
    }
}
