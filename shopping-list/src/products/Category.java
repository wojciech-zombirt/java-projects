package products;

public class Category {

    private final String name;

    public Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isSame(Category other) {
        return name.equals(other.getName());
    }
}
