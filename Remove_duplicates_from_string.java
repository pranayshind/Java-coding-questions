import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_duplicates_from_string {

    public static void main(String[] args) {

        String str = "hello world";
        Set<Character> set = new LinkedHashSet<>();
        for(char ch:str.toCharArray()){
            set.add(ch);
        }
        
        StringBuilder sb = new StringBuilder();
        for(char c:set){
            sb.append(c);
        }
        System.out.println(sb.toString());
        
    }
    
}
