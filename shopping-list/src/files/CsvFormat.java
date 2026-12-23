package files;

import products.*;

public class CsvFormat {

    private static final String HEADER = "Category,Product";
    private static final String SEPARATOR = ",";

    public String header() {
        return HEADER;
    }

    public boolean isProductLine(String line) {
        String[] parts = line.split(SEPARATOR);
        return !line.equals(HEADER) && parts.length == 2
                && !parts[0].isBlank() && !parts[1].isBlank();
    }

    public Product toProduct(String line) {
        String[] parts = line.split(SEPARATOR);
        Category category = new Category(parts[0].trim());
        return new Product(category, parts[1].trim());
    }

    public String toLine(Product product) {
        return product.getCategory().getName() + SEPARATOR + product.getName();
    }
}
