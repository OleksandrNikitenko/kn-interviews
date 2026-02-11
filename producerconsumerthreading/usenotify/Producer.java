package concurrency.producerconsumerthreading.usenotify;

import java.util.List;

public class Producer implements Runnable {
    final List<Integer> questionList;
    final int QUESTION_LIMIT = 5;
    private int questionNumber;

    public Producer(List<Integer> questionList) {
        this.questionList = questionList;
    }

    public void readQuestion(int questionNumber) throws InterruptedException {
        synchronized (this.questionList) {
            while (this.questionList.size() == QUESTION_LIMIT) {
                System.out.println("Questions have pilled up... wait for the answers");
                try {
                    questionList.wait();  // set thread on hold
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            synchronized (this.questionList) {
                System.out.println("New Question added to the list: " + questionNumber);
                this.questionList.add(questionNumber);
                Thread.sleep(100);
                questionList.notify(); // notify others to wake up (notify all is possible)
            }
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                readQuestion(this.questionNumber++);
            } catch (InterruptedException ignored) {
            }
        }
    }


}

