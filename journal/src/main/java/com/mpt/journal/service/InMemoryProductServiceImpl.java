package com.mpt.journal.service;


import com.mpt.journal.model.ProductModel;

import com.mpt.journal.repository.InMemoryProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryProductServiceImpl implements ProductService {
    private final InMemoryProductRepository ProductRepository;

    public InMemoryProductServiceImpl(InMemoryProductRepository productRepository) {
        this.ProductRepository = productRepository;
    }

    @Override
    public List<ProductModel> findAllproducts() {
        return ProductRepository.findAllproducts();
    }

    @Override
    public ProductModel findproductById(int id) {
        return ProductRepository.findproductById(id);
    }

    @Override
    public ProductModel addproduct(ProductModel product) {
        return ProductRepository.addproduct(product);
    }

    @Override
    public ProductModel updateproduct(ProductModel product) {
        return ProductRepository.updateproduct(product);
    }

    @Override
    public void deleteProduct(int id) {
        ProductRepository.deleteProduct(id);
    }

}
