package products;

public class Product {

    private final Category category;
    private final String name;

    public Product(Category category, String name) {
        this.category = category;
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public boolean isSame(Product other) {
        return category.isSame(other.getCategory()) && name.equals(other.getName());
    }
}
