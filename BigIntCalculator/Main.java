import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BigIntCalculation calculator = new BigIntCalculation();

        boolean keepGoing = true;
        while (keepGoing) {
            System.out.print("Enter expression (like 123 + 456 or 123 - 456), or press Enter to quit: ");
            String expression = scanner.nextLine();
            if (expression.equals("")) {
                keepGoing = false;
                System.out.print("Bye bye");
            }
            else {
            System.out.println(expression + " = " + calculator.evaluateExpression(expression));}
        }
       scanner.close();
    }}

