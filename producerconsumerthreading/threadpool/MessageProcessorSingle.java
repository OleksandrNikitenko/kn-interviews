package concurrency.producerconsumerthreading.threadpool;

public class MessageProcessorSingle {
    private final int message;

    public MessageProcessorSingle(int message) {
        this.message = message;
    }


    private void respondToMessage(){
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void run() {
        System.out.println("Thread: " + Thread.currentThread().getName() + " [RECEIVED] Message = " + this.message);
        // simulate response
        respondToMessage();
        System.out.println("Thread: " + Thread.currentThread().getName() + " (DONE) Processing Message = " + this.message);
    }


}
