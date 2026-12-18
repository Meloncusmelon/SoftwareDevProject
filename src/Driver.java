import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Math Expression Evaluator ===");
        System.out.println("Enter a math expression, or type 'exit' to quit.\n");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            //input exit and the program stops.
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            //if its math it just keeps going. -MA
            if (input.isEmpty()) {
                continue;
            }

            try {
                // Calls Expression Evaluator
                double result = ExpressionEvaluator.evaluate(input);
                System.out.println("Result: " + result + "\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }
}