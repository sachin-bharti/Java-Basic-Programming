package Variable;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Excep_Handling{
    static void menu() {
        System.out.println("Enter 'Q' to Exit..");
        System.out.println("Enter D : to perform Division");
    }

    static void division(Scanner scanner) {
        int attempt = 0;
        boolean userQuit = false;
        while (attempt < 3) {
            menu();
            String input = scanner.next();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Exiting...");
                break;
            } else if (input.equalsIgnoreCase("d")) {

                try {
                    System.out.println("Attempt : "+ (attempt +1));
                    System.out.println("Enter : Numerator ");
                    int num1 = scanner.nextInt();
                    System.out.println("Enter : Denominator ");
                    int num2 = scanner.nextInt();
                    int result = num1 / num2;
                    System.out.println("Result :" + result);
                    return;
                } catch (ArithmeticException e) {
                    System.out.println("Error : Divide by Zero ");
                    attempt++;
                } catch (InputMismatchException e) {
                    System.out.println("Error : Please Enter Numbers Only.");
                    scanner.next();
                    attempt++;
                }


            }
            else {
                System.out.println("Inviled option : please try again ");
                attempt++;
            }

        }


        System.out.println("Too many failed attempts. Program ended.");


    }
    public static void main(String... args){
        Scanner scanner = new Scanner(System.in);
        division(scanner);
        scanner.close();
        System.out.println("program Ended...");
    }
}
