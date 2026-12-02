import java.util.ArrayDeque;
import java.util.Scanner;

public class BalanceSymbol {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter symbols separated by spaces, ending with ; (e.g. ( 4 + ( 2 * 3 ) ) ;): ");
        String input = sc.nextLine().trim();

        if (!input.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        ArrayDeque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;

        for (char ch : input.toCharArray()) {
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[')) {
                    balanced = false;
                    break;
                }
            }
            // other character is ignored
        }

        if (balanced && stack.isEmpty())
            System.out.println("Result: Balance");
        else
            System.out.println("Result: Unbalance");
    }
}