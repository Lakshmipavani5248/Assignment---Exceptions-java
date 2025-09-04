import java.util.Scanner;

public class MultipleCatchExample 
{
    public static void main(String[] args)
 {
        Scanner sc = new Scanner(System.in);

        try
 {

            System.out.print("Enter a number: ");
            int num = Integer.parseInt(sc.nextLine()); 

            
            int result = 100 / num; 

            System.out.println("Result: " + result);

       
            int[] arr = {10, 20, 30};
            System.out.println("Element at index 5: " + arr[5]);

        }
 catch (NumberFormatException e) 
{
            System.out.println("Error: Invalid number format.");
        } 
catch (ArithmeticException e) 
{
            System.out.println("Error: Division by zero is not allowed.");
        } 
catch (ArrayIndexOutOfBoundsException e)
 {
            System.out.println("Error: Array index is out of bounds.");
        }
 catch (Exception e) 
{
            System.out.println("General Exception: " + e.getMessage());
        }

        System.out.println("Program continues after handling exceptions.");
        sc.close();
    }
}
