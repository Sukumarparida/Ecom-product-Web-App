package com.kce.Webapp.service;

import com.kce.Webapp.model.Product;
import com.kce.Webapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service

public class ProductService {
    @Autowired
    ProductRepo repo;
//    List<Product> product = new ArrayList<>(Arrays.asList(
//            new Product(101,"camera",10000),
//            new Product(102,"laptop",20000),
//            new Product(103,"iphone",30000)));

    public List<Product> getProduct(){
        return repo.findAll();
    }

    public Product getProductbyID(int proID) {
       return repo.findById(proID).orElse(new Product());
    }

    public void addProduct(Product prod){
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
      repo.save(prod);
    }

    public void deleteProduct(int prodID) {
        repo.deleteById(prodID);
    }
}
