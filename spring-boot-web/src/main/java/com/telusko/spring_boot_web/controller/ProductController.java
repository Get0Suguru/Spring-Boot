package com.telusko.spring_boot_web.controller;

import com.telusko.spring_boot_web.model.Product;
import com.telusko.spring_boot_web.services.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    productService service;

    @GetMapping("/products")
    public List<Product> respondWithProducts(){
        return service.getProducts();

    }

    // is for getting the data from the server
    @GetMapping("/products/{prodId}")
    public Product respondAsProductId(@PathVariable int prodId){
        return service.getProductById(prodId);
    }

    // is for posting data in the database
    @PostMapping("/products")
    public void addProduct(@RequestBody Product newProd){
        service.addToList(newProd);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product updatedProd){
        service.updateProd(updatedProd);
    }

    @DeleteMapping("/products/{prodId}")
    public void deletePord(@PathVariable int prodId){
        service.deleteProdById(prodId);
    }
}
