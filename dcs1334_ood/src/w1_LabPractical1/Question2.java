package w1_LabPractical1; //my Package name
import java.util.Scanner; //Scanner tool. It is use to read user's input like numbers  and words

public class Question2 { //Defines the class name
	public static void main(String[] args) { //Main function that runs code
		Scanner input = new Scanner(System.in); //Scanner tool
		
		System.out.print("Enter a number: "); //Ask user to enter a number
		int number = input.nextInt(); //Computer will save the number you entered an save it as number
		
		if (number % 2 == 0) { //Decision making statement that uses % operator to check if the remainder equals to 0 or not
			System.out.println(number + " is Even."); //If the number is even, the computer will display "Number is Even."
		} else { //If the entered number does not meet the if requirement it will move to the else requirement
			System.out.println(number + " is Odd."); //If the number is odd, the computer will display "Number is Odd."
		}
	}

}
