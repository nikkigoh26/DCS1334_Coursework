package w1_LabPractical1; //my Package Name
import java.util.Scanner; //Scanner tool. It is use to read user's input like numbers  and words

public class Question1 { //Defines the class name
	public static void main(String[] arg) { //Main function that runs code
		Scanner input = new Scanner(System.in); //Scanner tool
		
		System.out.print("Enter first number: "); //Ask user to enter first number
		int num1 = input.nextInt(); //Computer will save the first number entered and save it as num1
		
		System.out.print("Enter second number: "); //Ask user to enter second number
		int num2 = input.nextInt(); //Computer will save the second number entered and save it as num2
		
		int sum = num1 + num2; //Declares a new variable named sum and stores the result of num1 + num2
		System.out.println("The sum is: " + sum); //Prints the sum of num1 and num2
	}

}
