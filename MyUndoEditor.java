import java.util.Scanner;
import java.util.Stack;

class UndoEditor {
    private Stack<String> textStack;   // current words in the editor
    private Stack<String> undoStack;   // words removed by undo

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    // returns the removed word, or null if there is nothing to undo
    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack));   // order of removal
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));   // bottom > top
    }
}

public class MyUndoEditor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        System.out.println("Enter one word per line. Type UNDO to remove the last word, EXIT to finish.");

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.isEmpty()) continue;
            if (word.equals("EXIT")) break;

            if (word.equalsIgnoreCase("undo")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else {
                editor.addText(word);
            }
        }

        System.out.println();
        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}