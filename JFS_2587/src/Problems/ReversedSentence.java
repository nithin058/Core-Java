package Problems;

import java.util.Scanner;

public class ReversedSentence {
	/*
	 * QUESTION:
	 * Write a Java program to reverse the words in a given sentence.
	 *
	 * Concept:
	 * - Split the sentence into words
	 * - Print the words in reverse order
	 *
	 * Example:
	 * Input  : Java is fun
	 * Output : fun is Java
	 */
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		String str1=s.nextLine();
		
		String[] words=str1.split(" ");
		System.out.println(words);
		
		for(int i=words.length-1;i>=0;i--) {
			System.out.println(words[i]+ " ");
		}
		
	}
}
