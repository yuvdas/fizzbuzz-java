package fizzbuzz;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter range of numbers: ");//inputs
		int repeat = input.nextInt();//saves to word
		System.out.println("Base number 1: ");//inputs
		int firstFactor = input.nextInt();//saves to word
		System.out.println("Base number 2: ");//inputs
		int secondFactor = input.nextInt();//saves to word
		for (int counter = 0; counter < repeat; counter++) { //loop as many times as repeat 
			if ((counter + 1) % firstFactor == 0 & (counter + 1) % secondFactor == 0) { //if counter has a factor of 3 and 5
				System.out.println("FizzBuzz");//outputs result
			}
			else if ((counter + 1) % firstFactor == 0) { //if counter has a factor of 5
				System.out.println("Buzz");//outputs result
			}
			else if ((counter + 1) % secondFactor == 0) { //if counter has a factor of 3
				System.out.println("Fizz");//outputs result
			}
			else { //if counter does not have a factor of 3 or 5
				int factor = 0;//factor counter set to 0
				for (int i = 2; i <= (counter + 1); i++) { //loops as many times as length of counter
					if ((counter + 1) % i == 0) { //if i is a factor of counter
						factor++;//increment factor
					}
				}
				if (factor > 1) { //if counter is prime
					System.out.println("OOPS!");//outputs result
				}
				else { //if counter is not a prime
					System.out.println(counter + 1);//outputs result
				}
			}
		}
	}
}
