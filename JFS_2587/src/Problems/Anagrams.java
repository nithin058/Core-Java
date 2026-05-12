package Problems;

import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {
	/*
	 * QUESTION:
	 * Write a Java program to check whether two strings are Anagrams or not.
	 *
	 * Definition:
	 * Two strings are called Anagrams if they contain the same characters
	 * in the same frequency, but in any order.
	 *
	 * Example:
	 * Input  : listen
	 *          silent
	 * Output : Anagram
	 *
	 * Input  : hello
	 *          world
	 * Output : Not Anagram
	 */
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String str1=s.nextLine();
		String str2=s.nextLine();
		 // Step 1: Normalize strings (remove spaces + lowercase)
		str1=str1.replaceAll("//s", "").toLowerCase();
		str2=str2.replaceAll("//s", "").toLowerCase();//\\s = space-like things
		
		// Step 2: If lengths differ → not anagram
		if(str1.length()!=str2.length()) {
			System.out.println("not anagram");
		}
		else {
			 // Step 3: Convert to char arrays
			char[] ch1=str1.toCharArray();
			char[] ch2=str2.toCharArray();
			
			//step 4: sort both ways
			
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			
			//Step 5: Compare sorted arrays
			if(Arrays.equals(ch1, ch2)) {
				System.out.println("anagram");
			}else {
				System.out.println("not anagram");
			}
			
		}
		s.close();
/*  // Check only alphabets
            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }*/
		
	}
}
