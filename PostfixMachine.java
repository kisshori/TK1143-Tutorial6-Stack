import java.util.ArrayDeque;
import java.util.Scanner;

public class PostfixMachine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a postfix expression ending with ; (e.g. 4 2 3 * + ;): ");
        String line = sc.nextLine().trim();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        ArrayDeque<Integer> stack = new ArrayDeque<>();
        String[] tokens = line.split("\\s+");

        for (String token : tokens) {
            if (token.equals(";")) {
                break;                                   // stop reading
            } else if (token.matches("\\d+")) {          // operand
                stack.push(Integer.parseInt(token));
            } else {                                     // operator
                int operand2 = stack.pop();              // first pop = right operand
                int operand1 = stack.pop();              // second pop = left operand
                switch (token) {
                    case "+": stack.push(operand1 + operand2); break;
                    case "-": stack.push(operand1 - operand2); break;
                    case "*": stack.push(operand1 * operand2); break;
                    case "/": stack.push(operand1 / operand2); break;
                }
            }
        }
        System.out.println("Result: " + stack.pop());
    }
}