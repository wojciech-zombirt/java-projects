package console;

import products.*;
import files.*;
import exceptions.*;

public class ShoppingMenu {

    private static final String CATALOG_FILE = "products.csv";
    private static final String DEFAULT_LIST_FILE = "shopping_list.csv";

    private static final String ADD = "1";
    private static final String SHOW = "2";
    private static final String REMOVE = "3";
    private static final String SAVE = "4";
    private static final String EXIT = "0";

    private final Catalog catalog;
    private final ShoppingList shoppingList = new ShoppingList();
    private final UserInput input = new UserInput();
    private final ConsolePrinter printer = new ConsolePrinter();
    private final ProductPicker picker = new ProductPicker(input, printer);
    private final ShoppingListWriter writer = new ShoppingListWriter();

    public ShoppingMenu(Catalog catalog) {
        this.catalog = catalog;
    }

    public static void main(String[] args) {
        try {
            start();
        } catch (CatalogException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void start() throws CatalogException {
        Catalog catalog = new CatalogReader().read(CATALOG_FILE);
        new ShoppingMenu(catalog).RunApplication();
    }

    public void RunApplication() {
        String choice = "";
        while (!choice.equals(EXIT)) {
            printer.printMenu();
            choice = input.askText("Choose an option: ");
            handleSafely(choice);
        }
    }

    private void handleSafely(String choice) {
        try {
            handle(choice);
        } catch (InvalidChoiceException | ListSaveException e) {
            printer.printMessage(e.getMessage());
        }
    }

    private void handle(String choice) throws InvalidChoiceException, ListSaveException {
        switch (choice) {
            case ADD:
                addProduct();
                break;
            case SHOW:
                printer.printShoppingList(shoppingList);
                break;
            case REMOVE:
                removeProduct();
                break;
            case SAVE:
                saveList();
                break;
            case EXIT:
                printer.printMessage("Goodbye!");
                break;
            default:
                throw new InvalidChoiceException("Please choose an option from 0 to 4.");
        }
    }

    private void addProduct() throws InvalidChoiceException {
        Category category = picker.pickCategory(catalog.categories());
        Product product = picker.pickProduct(catalog.productsIn(category));
        shoppingList.add(product);
        printer.printMessage(product.getName() + " was added to the shopping list.");
    }

    private void removeProduct() throws InvalidChoiceException {
        Category category = picker.pickCategory(shoppingList.categories());
        Product product = picker.pickProduct(shoppingList.productsIn(category));
        shoppingList.remove(product);
        printer.printMessage(product.getName() + " was removed from the shopping list.");
    }

    private void saveList() throws ListSaveException {
        String fileName = askFileName();
        if (fileName.equals(CATALOG_FILE)) {
            throw new ListSaveException("You cannot save the list into the catalog file.");
        }
        writer.write(shoppingList, fileName);
        printer.printMessage("The shopping list was saved to " + fileName);
    }

    private String askFileName() {
        String fileName = input.askText("Enter a file name (press Enter for " + DEFAULT_LIST_FILE + "): ");
        if (fileName.isEmpty()) {
            return DEFAULT_LIST_FILE;
        }
        return fileName;
    }
}
