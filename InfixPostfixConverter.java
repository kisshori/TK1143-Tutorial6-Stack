import java.util.ArrayDeque;
import java.util.Scanner;

public class InfixPostfixConverter {

    static int precedence(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
        }
        return 0;
    }

    static boolean isOperator(char c) {
        return "+-*/^".indexOf(c) >= 0;
    }

    static String toPostfix(String infix) {
        infix = infix.replace('–', '-').replace('−', '-'); // handle en dash / minus sign
        ArrayDeque<Character> stack = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c)) {       // operand (can be multi-digit)
                int j = i;
                while (j < infix.length() && Character.isLetterOrDigit(infix.charAt(j))) j++;
                out.append(infix, i, j).append(' ');
                i = j;
            } else if (c == '(') {
                stack.push(c);
                i++;
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    out.append(stack.pop()).append(' ');
                if (!stack.isEmpty()) stack.pop();           // discard '('
                i++;
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(c)
                        || (precedence(stack.peek()) == precedence(c) && c != '^'))) {
                    out.append(stack.pop()).append(' ');
                }
                stack.push(c);
                i++;
            } else {
                i++;
            }
        }
        while (!stack.isEmpty()) out.append(stack.pop()).append(' ');
        return out.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an infix expression (e.g. 3 * ( 4 + 5 )): ");
        String line = sc.nextLine();
        System.out.println("RPN (postfix): " + toPostfix(line));
    }
}