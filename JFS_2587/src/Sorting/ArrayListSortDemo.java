package Sorting;
//to sort import collections

import java.util.ArrayList;
import java.util.Collections;
public class ArrayListSortDemo {
	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<String>();
		a.add("naveen");
		a.add("puthin");
		a.add("praveen");
		a.add("nithin");
		a.add("sachin");
		System.out.println("before sorting:"+ a);
		Collections.sort(a);//Does Sorting
		for(String a1:a) {
			System.out.println("After sort is applied:"+a1);
		}
		System.out.println("***************************");
		ArrayList<Integer> al=new ArrayList<>();
		al.add(9000);
		al.add(35000);
		al.add(7000);
		al.add(2000);
		al.add(10000);
		System.out.println("before sorting:"+ al);
		
		Collections.sort(al);//Does Sorting
		
		for(Integer a2:al) {
			System.out.println("After sort is applied:"+a2);
		}
	}
}
