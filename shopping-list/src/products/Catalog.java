package products;

import java.util.List;

public class Catalog {

    private final ProductList products;

    public Catalog(ProductList products) {
        this.products = products;
    }

    public List<Category> categories() {
        return products.categories();
    }

    public List<Product> productsIn(Category category) {
        return products.productsIn(category);
    }
}
