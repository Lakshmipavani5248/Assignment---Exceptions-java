public class FinallyExample
 {
    public static void main(String[] args)
 {
        try 
{
            System.out.println("Inside try block.");
            
            int a = 10, b = 0;
            int result = a / b;              
            System.out.println("Result: " + result); 
        } 
catch (ArithmeticException e) 
{
            System.out.println("Exception caught: Division by zero.");
        } finally {
            System.out.println("Finally block executed. (Always runs)");
        }

        System.out.println("Program continues after try-catch-finally.");
    }
}
