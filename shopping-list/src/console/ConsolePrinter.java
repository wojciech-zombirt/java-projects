package console;

import java.util.List;
import products.*;

public class ConsolePrinter {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMenu() {
        System.out.println();
        System.out.println("===== SHOPPING LIST =====");
        System.out.println("1. Add a product");
        System.out.println("2. Show the shopping list");
        System.out.println("3. Remove a product");
        System.out.println("4. Save the shopping list to a file");
        System.out.println("0. Exit");
    }

    public void printCategories(List<Category> categories) {
        System.out.println("\nCategories:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }
    }

    public void printProducts(List<Product> products) {
        System.out.println("\nProducts:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).getName());
        }
    }

    public void printShoppingList(ShoppingList shoppingList) {
        if (shoppingList.isEmpty()) {
            System.out.println("\nThe shopping list is empty.");
            return;
        }
        System.out.println("\nYour shopping list:");
        for (Category category : shoppingList.categories()) {
            System.out.println(category.getName() + ":");
            for (Product product : shoppingList.productsIn(category)) {
                System.out.println("   - " + product.getName());
            }
        }
    }
}
