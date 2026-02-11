package concurrency.producerconsumerthreading.threadpool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadPoolTest {

    public static void main(String[] args) {
        System.out.println(162/10);
//        testRunnable();
//        testOneThread();
    }


    private static void testRunnable() {

//        ExecutorService executor = Executors.newFixedThreadPool(1); // max number of threads to run
        ExecutorService executor = Executors.newFixedThreadPool(1000); // max number of threads to run

        for (int i = 0; i < 10000; i++) {
            Runnable processor = new MessageProcessor(i);
            executor.execute(processor);
        }
//        Runnable processor1 = new MessageProcessor(1);
//        executor.execute(processor1);
//
//        Runnable processor2 = new MessageProcessor(2);
//        executor.execute(processor2);
//
//        Runnable processor3 = new MessageProcessor(3);
//        executor.execute(processor3);

        executor.shutdown();
//        executor.shutdownNow(); force stop with all tasks

        System.out.println("horse"); // this is going to be the first line printed to console


//        while (!executor.isTerminated()){            // wait for executor to terminate and go with further code
//        }

        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("horse");
    }

    private static void testOneThread() {

        for (int i = 0; i < 10000; i++) {
            MessageProcessorSingle messageProcessorSingle = new MessageProcessorSingle(i);
            messageProcessorSingle.run();
        }
    }


}
