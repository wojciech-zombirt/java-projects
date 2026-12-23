package console;

import java.util.List;
import products.*;
import exceptions.*;

public class ProductPicker {

    private final UserInput input;
    private final ConsolePrinter printer;

    public ProductPicker(UserInput input, ConsolePrinter printer) {
        this.input = input;
        this.printer = printer;
    }

    public Category pickCategory(List<Category> categories) throws InvalidChoiceException {
        if (categories.isEmpty()) {
            throw new InvalidChoiceException("The list is empty.");
        }
        printer.printCategories(categories);
        int index = askIndex("Choose a category: ", categories.size());
        return categories.get(index);
    }

    public Product pickProduct(List<Product> products) throws InvalidChoiceException {
        printer.printProducts(products);
        int index = askIndex("Choose a product: ", products.size());
        return products.get(index);
    }

    private int askIndex(String question, int optionCount) throws InvalidChoiceException {
        int number = input.askNumber(question);
        if (number < 1 || number > optionCount) {
            throw new InvalidChoiceException("Please enter a number from 1 to " + optionCount + ".");
        }
        return number - 1;
    }
}
