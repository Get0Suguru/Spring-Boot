package com.telusko.spring_boot_web.services;

import com.telusko.spring_boot_web.model.Product;
import com.telusko.spring_boot_web.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



// here our job is to return the list of products (controller just have to deal with the client request and responding to it)

@Service
public class productService {

    // by the time we don't have database we using dummy data
//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101,"Iphone", 60000),
//            new Product(102, "Legion", 130000),
//            new Product(103, "Acer Monitor", 10000),
//            new Product(104, "greenSoul Monster T", 17000 )
//    ));

    // to use database i need its reference
    @Autowired
    ProductRepo repo;


    public List<Product> getProducts(){
        return repo.findAll();
    }

    public Product getProductById(int prodId){
//        return products.stream().filter(product -> product.getProdId() == prodId).findFirst()
//                        .orElse(new Product(100, "No Item", 0));
        return repo.findById(prodId).orElse(new Product());         //returns a choice like stuff
    }

    public void addToList(Product newProd){
//        products.add(newProd);
        repo.save(newProd);
    }

    public void updateProd(Product updatedProd){
//        int targetProdIndex = getProdIndexById(updatedProd.getProdId(), products);
//        products.set(targetProdIndex, updatedProd);
        repo.save(updatedProd);                                 //for newSave and update its same it just looks in list first
    }

    public void deleteProdById(int targetProdId){
//        int targetProdIndex = getProdIndexById(targetProdId, products);
//            products.remove(targetProdIndex);
        repo.deleteById(targetProdId);
    }


//------------------------------------------------------------------------------------------------------------------
/*      usefull methods which becomes useless now

    public int getProdIndexById(int prodId, List<Product> listOfTypeProducts) {
        for (int i = 0; i < listOfTypeProducts.size(); i++) {
            if (prodId == listOfTypeProducts.get(i).getProdId()) {
                return i;
            }
        }
        return 0;
    }

*/

}
