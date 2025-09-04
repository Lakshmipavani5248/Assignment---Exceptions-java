public class NestedTryCatchExample
 {
    public static void main(String[] args) 
{
        try
 {
            System.out.println("Outer try block starts.");

            int a = 10 / 2; 
            System.out.println("Outer division result: " + a);

            try 
{
                System.out.println("Inner try block starts.");

                int[] arr = {1, 2, 3};
                System.out.println("Accessing element at index 5: " + arr[5]); 

            }
 catch (ArrayIndexOutOfBoundsException e)
 {
                System.out.println("Inner catch: Array index out of bounds!");
            }

            System.out.println("Outer try block continues after inner try-catch.");

            int result = 10 / 0; 
        }
 catch (ArithmeticException e) 
{
            System.out.println("Outer catch: Division by zero!");
        }

        System.out.println("Program continues after outer try-catch.");
    }
}
