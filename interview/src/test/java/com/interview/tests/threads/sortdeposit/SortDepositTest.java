package com.interview.tests.threads.sortdeposit;

import com.interview.threads.sortdeposit.DepositWorker;
import com.interview.threads.sortdeposit.Product;
import com.interview.threads.sortdeposit.SorterWorker;

import java.util.List;

public class SortDepositTest {


    /**
     * Sorting and Depositing the products
     * <br/>
     * SorterWorker - responsible for the generation of the products
     * DepositWorker - responsible for the processing of the products
     * <br/>
     * At the moment we have 1 instance of SorterWorker which generates 'x' products
     * and 1 instance of the DepositWorker, who processes the sorted products
     * they work sequentially, which leads to the slow performance
     * <br/>
     * The task is to create 3 DepositWorker instances to process the sorted products in parallel
     * Deposit workers shouldn't wait for the Sorter worker to finish sorting the products
     * They should start doing their job as soon as at least 1 product is available.
     * <br/>
     * (!) Keep in mind that a single product can be processed only once, otherwise the worker will be broken.
     */
    public static void main(String[] args) {
        SorterWorker sorter = new SorterWorker(1, 20);
        List<Product> productList = sorter.sortProducts();

        DepositWorker deposit = new DepositWorker(1, productList);
        int processed = deposit.depositProducts();
        
        System.out.println("[FINISH] Total sorted & deposited products: " + processed);
    }


}
