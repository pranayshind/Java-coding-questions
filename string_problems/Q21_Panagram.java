package string_problems;

import java.util.Scanner;

//panagram means one stringcontain all alphabets. ex. The quick brown fox jumps over the lazy dog
/*We need to check whether all 26 alphabet characters are present.

We can use a boolean array of size 26.

Why?
- Index 0 represents a.
- Index 1 represents b.
- Index 2 represents c.
- ...
- Index 25 represents z.
Initially, all positions are false.

Whenever we find a character, we mark its corresponding position as true.

Finally, check whether all 26 positions are true.*/
public class Q21_Panagram {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		
		//initiate empty boolean alphabet array to store each character boolean value,
		//bydefault boolean value is false
		boolean[] alphabets = new boolean[26];
		
		//initiate counter to check
		int counter=0;
		
		//iterate over string
		for(int i=0;i<=input.length()-1;i++) {
			
			//check if character is between a to z
			char ch = input.toLowerCase().charAt(i);
			if(ch>='a' && ch<='z') {
				
			
				int n = ch - 'a' ;//to count index in alphabet array
				//check if alphabet is checked yet or not , if aplhabet is not check then its still false
				if(!alphabets[n]) {
					
					alphabets[n] = true;
					counter++;
					
				}
				
			}
		}
		
		if(counter == 26) {
			System.out.println("String is panagram");
		}
		else {
			System.out.println("String is not panagram");
		}
		
	}

}
