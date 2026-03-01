package com.kce.Webapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;
@Entity
@Component
@Data
@AllArgsConstructor
public class Product {
    public Product(){

    }
    @Id
    private int proId;
    private String proname;
    private int price;

    @Override
    public String toString() {
        return "Product{" +
                "proId=" + proId +
                ", proname='" + proname + '\'' +
                ", price=" + price +
                '}';
    }
}
