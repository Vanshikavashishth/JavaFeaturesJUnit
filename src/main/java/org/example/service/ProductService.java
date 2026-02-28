package org.example.service;

import org.example.model.Product;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ProductService {

    public List<Double> applyDiscount(List<Product> products, Function<Product, Double> discountFunction){
        return products.stream().map(discountFunction).collect(Collectors.toList());
    }
}
