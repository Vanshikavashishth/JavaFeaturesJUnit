package org.example.service;

import org.example.model.Product;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Function;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {

    private final ProductService service = new ProductService();

    @Test
    void test10PercentDiscount(){

        Product product = new Product("RTX 5060 Rs. ", 60000);
        Function<Product, Double> discount = p -> p.getPrice() * 0.9;

        List<Double> result = service.applyDiscount(List.of(product), discount);

        assertEquals(54000, result.get(0));
    }

    @Test
    void testZeroDiscount(){

        Product product = new Product("Samsung S25 Ultra Rs. ", 120000);
        Function<Product, Double> discount = Product::getPrice;

        List<Double> result = service.applyDiscount(List.of(product), discount);
        assertEquals(120000, result.get(0));
    }

    @Test
    void testNegativePriceThrowsException(){

        assertThrows(IllegalArgumentException.class, () -> new Product("Invalid", -100));
    }
}
