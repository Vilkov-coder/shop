package dao;

import domain.Product;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ProductDAOTest {

    @Test
    public void testFindAll() {
        ProductDAO dao = new ProductDAO();

        List<Product> products = dao.findAll();

        assertNotNull(products);
    }

    @Test
    public void testInsert() {
        ProductDAO dao = new ProductDAO();

        Product p = new Product(
                "TestProduct",
                "TestBrand",
                10,
                99.99
        );

        dao.insert(p);

        List<Product> products = dao.findAll();

        boolean found = false;

        for (Product product : products) {
            if ("TestProduct".equals(product.getNameProduct())) {
                found = true;
                break;
            }
        }

        assertTrue(found);
    }
}