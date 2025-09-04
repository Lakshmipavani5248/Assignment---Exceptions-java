import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CheckedUncheckedExample
 {
    public static void main(String[] args)
 {
        try
 {
         
            File file = new File("data.txt"); 

            Scanner fileScanner = new Scanner(file);

            System.out.println("Reading from file:");
            while (fileScanner.hasNextLine())
 {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();


            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number to divide 100: ");
            int num = sc.nextInt();
            int result = 100 / num; 
            System.out.println("Result: " + result);

            sc.close();

        }
 catch (FileNotFoundException e) 
{  
            System.out.println("Error: File not found. Please check the filename.");
        }
 catch (ArithmeticException e)
 {     
            System.out.println("Error: Division by zero is not allowed.");
        } 
catch (Exception e) 
{             
            System.out.println("General Exception: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}
