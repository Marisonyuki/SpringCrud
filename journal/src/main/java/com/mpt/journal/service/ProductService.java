package com.mpt.journal.service;

import com.mpt.journal.model.ProductModel;
import java.util.List;
public interface ProductService {
    public List<ProductModel> findAllproducts();
    public ProductModel findproductById(int id);
    public ProductModel addproduct(ProductModel product);
    public ProductModel updateproduct(ProductModel product);
    public void deleteProduct(int id);
}
