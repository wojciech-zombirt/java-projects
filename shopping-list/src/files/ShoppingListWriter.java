package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import products.*;
import exceptions.*;

public class ShoppingListWriter {

    private final CsvFormat format = new CsvFormat();

    public void write(ShoppingList shoppingList, String fileName) throws ListSaveException {
        List<String> lines = toLines(shoppingList);
        writeLines(lines, fileName);
    }

    private List<String> toLines(ShoppingList shoppingList) {
        List<String> lines = new ArrayList<>();
        lines.add(format.header());
        for (Category category : shoppingList.categories()) {
            for (Product product : shoppingList.productsIn(category)) {
                lines.add(format.toLine(product));
            }
        }
        return lines;
    }

    private void writeLines(List<String> lines, String fileName) throws ListSaveException {
        try {
            Files.write(Path.of(fileName), lines);
        } catch (IOException e) {
            throw new ListSaveException("Cannot save the shopping list to " + fileName);
        }
    }
}
