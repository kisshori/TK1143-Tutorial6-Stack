import java.util.ArrayDeque;
import java.util.Scanner;

public class BalanceHTML {

    static boolean isBalanced(String line) {
        ArrayDeque<String> stack = new ArrayDeque<>();
        int i = 0;
        while (i < line.length()) {
            if (line.charAt(i) == '<') {
                int end = line.indexOf('>', i);
                if (end == -1) return false;
                String tag = line.substring(i + 1, end).replace(" ", "").toLowerCase();
                if (tag.startsWith("/")) {                     // closing tag
                    String name = tag.substring(1);
                    if (stack.isEmpty() || !stack.pop().equals(name)) return false;
                } else {                                       // opening tag
                    stack.push(tag);
                }
                i = end + 1;
            } else {
                i++;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a line of HTML (tags: p, b, i, u): ");
        String line = sc.nextLine();
        System.out.println("Result: " + (isBalanced(line) ? "Balance" : "Not balance"));
    }
}