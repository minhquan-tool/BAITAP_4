package murach.data;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import murach.business.Product;

/** Self-contained verification checks for ProductIO. */
public class ProductIOSelfTest {
    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile("products-test-", ".txt");
        try {
            Files.writeString(tempFile,
                    "8601|86 (the band) - True Life Songs and Pictures|14.95\n"
                    + "\n"
                    + "pf01|Paddlefoot - The first CD|12.95\n",
                    StandardCharsets.UTF_8);

            ArrayList<Product> products = ProductIO.getProducts(tempFile);
            assert products.size() == 2;
            assert "8601".equals(products.get(0).getCode());
            assert products.get(1).getPrice().compareTo(new BigDecimal("12.95")) == 0;

            Product found = ProductIO.getProduct("PF01", tempFile.toString());
            assert found != null && "Paddlefoot - The first CD".equals(found.getDescription());
            assert ProductIO.getProduct("missing", tempFile.toString()) == null;
            System.out.println("ProductIO checks passed");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
