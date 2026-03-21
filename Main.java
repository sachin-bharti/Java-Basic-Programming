package Variable;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String... args){
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Enter Numerator");
            int num1 = scanner.nextInt();
            System.out.println("Enter Denominator");
            int num2 = scanner.nextInt();
            double result = (double) num1 / num2;
            System.out.println("Result : "+ result);


        }
        catch (ArithmeticException e) {
            System.out.println("Error : Divide By Zero");
        }
        catch (InputMismatchException e) {
            System.out.println("Error : Please Enter Number only");
        }
        finally {
            scanner.close();
            System.out.println("Program ended..");
        }
    }
}
