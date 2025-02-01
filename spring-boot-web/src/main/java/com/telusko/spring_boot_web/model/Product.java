package com.telusko.spring_boot_web.model;

// it act as an entity for our each product


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;


@Entity
public class Product {

    @Id
    private int prodId;
    private String prodName;
    private int price;

    // no argument constructor
    public Product(){

    }

    // all argument constructor //
    public Product(int prodId, String prodName, int price) {
        this.prodId = prodId;
        this.prodName = prodName;
        this.price = price;
    }

//-------------------------------------------------------------------------------------------------------------------

    public int getProdId() {
        return prodId;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }


}

