import java.util.Scanner;

public class StringToIntegerExample
 {
    public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String input = sc.nextLine();

        try 
{
            int number = Integer.parseInt(input);  
            System.out.println("Converted number: " + number);
        }
 catch (NumberFormatException e)
 {
            System.out.println("Error: Invalid input. Please enter a valid number.");
        }

        System.out.println("Program continues after exception handling.");
        sc.close();
    }
}
