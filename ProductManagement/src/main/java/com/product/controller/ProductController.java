package com.product.controller;

import com.product.model.Product;
import com.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class ProductController {

    @Autowired
    ProductService service;


    @PostMapping("product")
    public ResponseEntity<Product> add(@RequestParam("name") String name,
                                       @RequestPart("imageData") MultipartFile image) throws IOException {
        Product prod= new Product();
        prod.setName(name);
        prod.setImageData(image.getBytes());
        prod.setImageName(image.getOriginalFilename());
        prod.setImageType(image.getContentType());
        return new ResponseEntity<>(prod, HttpStatus.OK);
    }
}
