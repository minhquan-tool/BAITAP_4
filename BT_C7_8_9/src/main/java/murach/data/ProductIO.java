package murach.data;

import jakarta.servlet.ServletContext;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import murach.business.Product;

/** Reads Product records from WEB-INF/products.txt for Exercise 9-2. */
public class ProductIO {
    private static final String PRODUCTS_RESOURCE = "/WEB-INF/products.txt";

    /** Loads all products via ServletContext, supporting both unpacked directories and packed WARs. */
    public static ArrayList<Product> getProducts(ServletContext context) {
        String realPath = context.getRealPath(PRODUCTS_RESOURCE);
        if (realPath != null) {
            Path path = Path.of(realPath);
            if (Files.exists(path)) {
                return getProducts(path);
            }
        }
        try (InputStream in = context.getResourceAsStream(PRODUCTS_RESOURCE)) {
            if (in == null) {
                return new ArrayList<>();
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return parseProducts(reader);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static ArrayList<Product> getProducts(String filepath) {
        return getProducts(Path.of(filepath));
    }

    public static ArrayList<Product> getProducts(Path filepath) {
        if (!Files.exists(filepath)) {
            return new ArrayList<>();
        }
        try (BufferedReader reader = Files.newBufferedReader(filepath, StandardCharsets.UTF_8)) {
            return parseProducts(reader);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /** Finds a product by code (case-insensitive) via ServletContext, returning null if absent. */
    public static Product getProduct(String code, ServletContext context) {
        if (code == null || code.isBlank()) {
            return null;
        }
        for (Product product : getProducts(context)) {
            if (product.getCode().equalsIgnoreCase(code.trim())) {
                return product;
            }
        }
        return null;
    }

    public static Product getProduct(String code, String filepath) {
        if (code == null || code.isBlank()) {
            return null;
        }
        for (Product product : getProducts(filepath)) {
            if (product.getCode().equalsIgnoreCase(code.trim())) {
                return product;
            }
        }
        return null;
    }

    private static ArrayList<Product> parseProducts(BufferedReader reader) throws IOException {
        ArrayList<Product> products = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }
            String[] parts = line.split("\\|", -1);
            if (parts.length < 3) {
                continue;
            }
            products.add(new Product(parts[0].trim(), parts[1].trim(), parts[2].trim()));
        }
        return products;
    }
}
