package console;

import java.util.Scanner;
import exceptions.*;

public class UserInput {

    private final Scanner scanner = new Scanner(System.in);

    public String askText(String question) {
        System.out.print(question);
        return scanner.nextLine().trim();
    }

    public int askNumber(String question) throws InvalidChoiceException {
        String text = askText(question);
        return toNumber(text);
    }

    private int toNumber(String text) throws InvalidChoiceException {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new InvalidChoiceException("This is not a number: " + text);
        }
    }
}
