package concurrency.producerconsumerthreading.blockingqueue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
    BlockingQueue<Integer> questionQueue;
    int questionNumber = 0;

    public Producer(BlockingQueue<Integer> questionQueue) {
        this.questionQueue = questionQueue;
    }

    private synchronized int getNextQuestion() {
        int nextQuestion = this.questionNumber++;
        System.out.println("Got new question: " + nextQuestion);
        return nextQuestion;
    }


    @Override
    public void run() {
        while (true) {
            try {
//            synchronized (this) {                          // bad practise, two synchronisation blocks
//                this.questionQueue.put(getNextQuestion());
//            }
                synchronized (this) {
                    int nextQuestion = this.questionNumber++;
                    System.out.println("Got new question: " + nextQuestion);
                    this.questionQueue.put(nextQuestion);
                }
            } catch (InterruptedException ignored) {
            }
        }
    }


}

