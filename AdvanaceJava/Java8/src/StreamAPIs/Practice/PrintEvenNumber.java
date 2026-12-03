package StreamAPIs.Practice;

import java.lang.module.FindException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class PrintEvenNumber {
	public static void main(String[] args) {
		//Print Even number & greater than 25 number
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,25,30,45,50,65,70,85,90,100));
//		list.stream().filter(i->i%2==0).forEach(i->System.out.println(i));		
//		list.stream().filter(i->i>25).forEach(i->System.out.println(i));\
		
		// print the names whose names length is greater than 5
//		ArrayList<String> list = new ArrayList<>(Arrays.asList("Dhiraj","Jay","Adesh","Suyash","Vedant"));
//		list.stream().filter(i->i.length()>5).forEach(i->System.out.println(i));
	
		// Print the total sum
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,80,90,100));
//		int sum = list.stream().reduce(0,(a,b)->a+b);
//		System.out.println(sum);

		// Print Max number in list
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,80,90,100));
//		int maximumNumber = list.stream().max(Integer::compareTo).get();
//		System.out.println(maximumNumber);
		
		// Print Min Number in list
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,80,90,100));
//		int minimumNumber = list.stream().min(Integer::compareTo).get();
//		System.out.println(minimumNumber);
		
	    // Print Ascending Numbers
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,1,90,100));
//		list.stream().sorted().forEach(i->System.out.println(i));	
		
		// Print Descending Numbers
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,1,90,100));
//		list.stream().sorted((a,b)->b.compareTo(a)).forEach(i->System.out.println(i));	
		
		// Sort String list in Alphabetical order
//		ArrayList<String> list = new ArrayList<>(Arrays.asList("Jay","Dhiraj","Adesh","Suyash"));
//		list.stream().sorted().forEach(i->System.out.println(i));	
		
		
		// Filter numbers greater than 25. Square each remaining number using map(). Print the resulting numbers.4
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70,1,90,100));
//		list.stream().filter(i->i>25).map(i->i*i).forEach(i->System.out.println(i));
		
		// Remove Duplicate numbers 
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,10,20,30,40,50,60,70,1,90,100));
//		list.stream().distinct().forEach(i->System.out.println(i));
		
		// Reomve Duplicate names, print remaining names
//		ArrayList<String> list = new ArrayList<>(Arrays.asList("Jay", "Adesh", "Dhiraj","Adesh","Suyash"));
//		list.stream().distinct().sorted().forEach(i->System.out.println(i));

		
		// Count the numbers which is greater than 30
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,17,20,33,40,60,0,29,1,90,100));
//		Long count = list.stream().filter(i->i>30).count();
//		System.out.println(count);
		
//		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,17,20,33,40,60,29,22,90,100));
//		boolean ans = list.stream().allMatch(i->i>5);
//		System.out.println(ans);
		
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,17,20,33,40,60,29,21,90,100));
		boolean ans = list.stream().anyMatch(i->i%7==0);
		System.out.println(ans);
	}
}
