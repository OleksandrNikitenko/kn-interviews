package concurrency.producerconsumerthreading.usenotify;

import java.util.List;

public class Consumer implements Runnable{
    final List<Integer> questionList;

    public Consumer(List<Integer> questionList) {
        this.questionList = questionList;
    }


    public void answerQuestion() throws InterruptedException {
        synchronized (this.questionList) {
            while (this.questionList.isEmpty()) {
                System.out.println("No questions to answer.. waiting for the Producer to get questions");
                try {
                    questionList.wait();  // set thread on hold
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            synchronized (this.questionList) {
                Thread.sleep(5000);
                System.out.println("Answered Question: " + this.questionList.remove(0) );
                         questionList.notify(); // notify others to wake up (notify all is possible)
            }
        }
    }


    @Override
    public void run() {
        while (true) {
            try {
                answerQuestion();
            } catch (InterruptedException ignored) {
            }
        }
    }


}
