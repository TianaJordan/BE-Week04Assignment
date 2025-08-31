package week04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Java04CodingProject {

	public static void main(String[] args) {


		// 1. Create an array of int called ages that contains the following values: 3, 9, 23, 64, 2, 8, 28, 93.
		//		a. Programmatically subtract the value of the first element in the array from the value in the last element of the array (i.e. do not use ages[7] in your code). Print the result to the console.  

		//		b. Create a new array of int called ages2 with 9 elements (ages2 will be longer than the ages array, and have more elements).  

		//			i. Make sure that there are 9 elements of type int in this new array.  
					
		//			ii. Repeat the subtraction from Step 1.a. (Programmatically subtract the value of the first element in the new array ages2 from the last element of ages2). 
					
		//			iii. Show that using the index values for the elements is dynamic (works for arrays of different lengths).
		
		//		c. Use a loop to iterate through the array and calculate the average age. Print the result to the console.
		
			System.out.println("Question 1:");
			
			int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
			System.out.println(ages[ages.length-1] - ages[0]);
			
			int[] ages2 = {5, 10, 15, 20, 25, 30, 35, 40, 45};
			System.out.println(ages2[ages2.length-1] - ages2[0]);
			
			int sum = 0;
			for (int number : ages2) {
				sum += number;
			}
			System.out.println(sum / ages2.length);
			
			System.out.println("----------------------");
		
		// 2. Create an array of String called names that contains the following values: “Sam”, “Tommy”, “Tim”, “Sally”, “Buck”, “Bob”.

		//		a. Use a loop to iterate through the array and calculate the average number of letters per name. Print the result to the console.

		//		b. Use a loop to iterate through the array again and concatenate all the names together, separated by spaces, and print the result to the console.
		
			System.out.println("Question 2:");
			
			String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
			int sumOfLetters = 0;
			for (String name : names) {
				sumOfLetters += name.length();
			}
			
			StringBuilder concatenatedNames = new StringBuilder();
			for (int i = 0; i < names.length; i++) {
				concatenatedNames.append(names[i]);
				if (i < names.length-1) {
					concatenatedNames.append(" ");
				}
			}	
			System.out.println(sumOfLetters / names.length);
			System.out.println(concatenatedNames.toString());
			
			System.out.println("----------------------");
			
		// 3. How do you access the last element of any array?
		
			System.out.println("Question 3:");
			System.out.println("arrayName.length-1 will access the last element in an array.");
			System.out.println("----------------------");

		// 4. How do you access the first element of any array?
		
			System.out.println("Question 4:");
			System.out.println("arrayName[0] will access the first element in an array.");	
			System.out.println("----------------------");
		
		// 5. Create a new array of int called nameLengths. Write a loop to iterate over the previously created names array and add the length of each name to the nameLengths array.
		
			System.out.println("Question 5:");
			
			int[] nameLengths = new int[names.length];
			for (int i = 0; i < names.length; i++) {
				nameLengths[i] = names[i].length();
			}
			System.out.println(Arrays.toString(nameLengths));
			
			System.out.println("----------------------");
		
		// 6. Write a loop to iterate over the nameLengths array and calculate the sum of all the elements in the array. Print the result to the console.
		
			System.out.println("Question 6:");
			
				int sumOfElements = 0;
				for(int i = 0; i < nameLengths.length; i++) {
					sumOfElements += nameLengths[i];
			}
			System.out.println(sumOfElements);
			
			System.out.println("----------------------");
			
		// 7. Write a method that takes a String, word, and an int, n, as arguments and returns the word concatenated to itself n number of times. (i.e. if I pass in “Hello” and 3, I expect the method to return “HelloHelloHello”).
		
			System.out.println("Question 7:");
			System.out.println(multiplyString("Hello", 3));
			System.out.println("----------------------");
			
		// 8. Write a method that takes two Strings, firstName and lastName, and returns a full name (the full name should be the first and the last name as a String separated by a space).
		
			System.out.println("Question 8:");
			System.out.println(createFullName("Tiana", "Jordan"));
			System.out.println(createFullName("John", "Doe"));
			System.out.println("----------------------");
		
		// 9. Write a method that takes an array of int and returns true if the sum of all the ints in the array is greater than 100.
		
			System.out.println("Question 9:");
			
			int[] numbers = {23, 8, 10, 13, 28};
			int[] numbers2 = {23, 8, 10, 13, 28, 40};
			System.out.println(isGreaterThan100(numbers));
			System.out.println(isGreaterThan100(numbers2));
			
			System.out.println("----------------------");
		 
		// 10. Write a method that takes an array of double and returns the average of all the elements in the array.
		
			System.out.println("Question 10:");
			
			double[] numbers3 = {19.99, 25.95, 50.25};
			System.out.println(findAverage(numbers3));
			
			System.out.println("----------------------");
			
		// 11. Write a method that takes two arrays of double and returns true if the average of the elements in the first array is greater than the average of the elements in the second array.
		
			System.out.println("Question 11:");
			
			double[] array1 = {1.35, 3.57, 5.79};
			double[] array2 = {2.22, 2.46, 4.46, 4.68};
			System.out.println(isAverage1GreaterThanAverage2(array1, array2));
			
			System.out.println("----------------------");
			
		// 12. Write a method called willBuyDrink that takes a boolean isHotOutside, and a double moneyInPocket, and returns true if it is hot outside and if moneyInPocket is greater than 10.50.
		
			System.out.println("Question 12:");
			
			System.out.println(willBuyDrink(true, 10.15));
			System.out.println(willBuyDrink(false, 10.99));
			System.out.println(willBuyDrink(true, 10.99));
			
			System.out.println("----------------------");
			
		// 13. Create a method of your own that solves a problem. In comments, write what the method does and why you created it.
			
			System.out.println("Question 13:");

			List<String> flowers = new ArrayList<>(Arrays.asList("Carnation", "Violet", "Daffodil", "Daisy", "Lily of the Valley", "Rose", "Water Lily", "Poppy", "Aster", "Marigold", "Chrysanthemum", "Holly"));
			System.out.println(flowers);
			System.out.println(sortStringsAlphabetically(flowers));
	}
	
	
	// METHOD 13:
	
	public static List<String> sortStringsAlphabetically(List<String> list) {
		List<String> sortedList = new ArrayList<>(list);
		Collections.sort(sortedList);
		return sortedList;
	}
	
	// METHOD 12:
	
	public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
		if (isHotOutside == true && moneyInPocket > 10.50) {
			return true;
		} else {
			return false;
		}
	}
	
	// METHOD 11:	
	
	public static boolean isAverage1GreaterThanAverage2(double[] array1, double[] array2) {
		double average1 = findAverage(array1);
		double average2 = findAverage(array2);
		if (average1 > average2) {
			return true;
		} else {
			return false;
		}
	}
	
	// METHOD 10:
	
	public static double findAverage(double[] numbers) {
		double sum = 0;
		for (double number : numbers) {
			sum += number;
		}
		return sum / numbers.length;
	}
	
	// METHOD 9:
	
	public static boolean isGreaterThan100(int[] numbers) {
		int sum = 0;
		for (int number : numbers) {
			sum += number;
		}
		if (sum > 100) {
			return true;
		} else {
			return false;
		}
	}
	
	// METHOD 8:
	
	public static String createFullName(String firstName, String lastName) {
		String fullName = firstName + " " + lastName;
		return fullName;
	}
	
	// METHOD 7:

	public static String multiplyString(String word, int n) {
		String result = "";
		for (int i = 0; i < n; i++ ) {
			result += word;
		}
		return result;
	}
	
}
