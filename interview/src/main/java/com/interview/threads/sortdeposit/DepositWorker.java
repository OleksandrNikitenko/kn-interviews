package com.interview.threads.sortdeposit;

import java.util.List;

public class DepositWorker {


    private final int id;
    private final List<Product> productPool;


    public DepositWorker(int id, List<Product> productPool) {
        this.id = id;
        this.productPool = productPool;
    }


    public int depositProducts() {
        int processed = 0;
        for (Product product : productPool) {
            System.out.printf("[DEPOSIT #%d] Depositing product: %s..\n", this.id, product);
            if (product.isProcessed()) {
                throw new RuntimeException(
                        "[DEPOSIT #" + this.id + "] The worker is broken. The product is already processed: " + product
                );
            }

            // doing the job..
            try {
                Thread.sleep((long) (Math.random() * 200));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            product.setProcessed(true);
            processed++;
        }
        return processed;
    }


}
