import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadExample
 {
    public static void main(String[] args) 
{
        try 
{
            
            File file = new File("sample.txt");
            Scanner sc = new Scanner(file);

            System.out.println("File contents:");
            while (sc.hasNextLine())
 {
                String line = sc.nextLine();
                System.out.println(line);
            }

            sc.close();
        } 
catch (FileNotFoundException e)

 {
            System.out.println("Error: File not found. Please check the file path.");
        }

        System.out.println("Program continues after exception handling.");
    }
}
