import java.util.Scanner;

public class ThrowsKeywordExample
 {

   
    static int divide(int a, int b) throws ArithmeticException
 {
        return a / b; 
    }

    public static void main(String[] args)
 {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        try {
            
            int result = divide(num1, num2);
            System.out.println("Result: " + result);
        }
 catch (ArithmeticException e) 
{
            System.out.println("Error: Division by zero is not allowed.");
        }

        System.out.println("Program continues after exception handling.");
        sc.close();
    }
}
