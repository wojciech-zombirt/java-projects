package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import products.*;
import exceptions.*;

public class CatalogReader {

    private final CsvFormat format = new CsvFormat();

    public Catalog read(String fileName) throws CatalogException {
        List<String> lines = readLines(fileName);
        ProductList products = toProducts(lines);
        if (products.isEmpty()) {
            throw new CatalogException("The catalog file " + fileName + " has no products.");
        }
        return new Catalog(products);
    }

    private List<String> readLines(String fileName) throws CatalogException {
        try {
            return Files.readAllLines(Path.of(fileName));
        } catch (IOException e) {
            throw new CatalogException("Cannot read the catalog file " + fileName);
        }
    }

    private ProductList toProducts(List<String> lines) {
        ProductList products = new ProductList();
        for (String line : lines) {
            if (format.isProductLine(line)) {
                products.add(format.toProduct(line));
            }
        }
        return products;
    }
}
