package com.mpt.journal.repository;

import com.mpt.journal.model.ProductModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryProductRepository {
    private List<ProductModel> products = new ArrayList<>();

    private AtomicInteger idCounter = new AtomicInteger(1);

    public ProductModel addproduct(ProductModel product) {
        product.setId(idCounter.getAndIncrement()); // Установка уникального ID
        products.add(product);
        return product;
    }

    public ProductModel updateproduct(ProductModel product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == product.getId()) {
                products.set(i, product);
                return product;
            }
        }
        return null; // Студент не найден
    }

    public void deleteProduct(int id) {
        products.removeIf(game -> game.getId() == id);
    }

    public List<ProductModel> findAllproducts() {
        return new ArrayList<>(products);
    }

    public ProductModel findproductById(int id) {
        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
