package products;

import java.util.List;
import exceptions.*;

public class ShoppingList {

    private final ProductList products = new ProductList();

    public void add(Product product) throws InvalidChoiceException {
        if (products.contains(product)) {
            throw new InvalidChoiceException(product.getName() + " is already on the shopping list.");
        }
        products.add(product);
    }

    public void remove(Product product) {
        products.remove(product);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public List<Category> categories() {
        return products.categories();
    }

    public List<Product> productsIn(Category category) {
        return products.productsIn(category);
    }
}
