package com.product.service;
import com.product.model.Product;
import com.product.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    public Product add(Product product) throws IOException {
    return repo.save(product);


    }
}
