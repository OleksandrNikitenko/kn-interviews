package concurrency.producerconsumerthreading.blockingqueue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerTest {

    public static void main(String[] args) {
        BlockingQueue<Integer> questionsQueue = new ArrayBlockingQueue<>(5); // capacity (limit)



        Thread t1 = new Thread(new Producer(questionsQueue));
        Thread t2 = new Thread(new Consumer(questionsQueue));

        t1.start();
        t2.start();
    }


}
