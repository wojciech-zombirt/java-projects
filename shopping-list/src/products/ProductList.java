package products;

import java.util.ArrayList;
import java.util.List;

public class ProductList {

    private final List<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public void remove(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).isSame(product)) {
                products.remove(i);
                return;
            }
        }
    }

    public boolean contains(Product product) {
        for (Product current : products) {
            if (current.isSame(product)) {
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public List<Category> categories() {
        List<Category> categories = new ArrayList<>();
        for (Product product : products) {
            if (!containsCategory(categories, product.getCategory())) {
                categories.add(product.getCategory());
            }
        }
        return categories;
    }

    public List<Product> productsIn(Category category) {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategory().isSame(category)) {
                result.add(product);
            }
        }
        return result;
    }

    private boolean containsCategory(List<Category> categories, Category category) {
        for (Category current : categories) {
            if (current.isSame(category)) {
                return true;
            }
        }
        return false;
    }
}
