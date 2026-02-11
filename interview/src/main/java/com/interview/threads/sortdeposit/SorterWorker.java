package com.interview.threads.sortdeposit;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;

public class SorterWorker {


    private final int id;
    private final int totalProducts;


    public SorterWorker(int id, int totalProducts) {
        this.id = id;
        this.totalProducts = totalProducts;
    }


    private Product sortSingleProduct(int productID) {
        return new Product(productID, Faker.instance().beer().name());
    }


    public List<Product> sortProducts() {
        List<Product> productList = new ArrayList<>();
        for (int i = 1; i <= this.totalProducts; i++) {
            System.out.printf("[SORTER #%d] Producing work %d..\n", this.id, i);

            // doing the job..
            try {
                Thread.sleep((long) (Math.random() * 200));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            productList.add(sortSingleProduct(i));
        }
        return productList;
    }


}
