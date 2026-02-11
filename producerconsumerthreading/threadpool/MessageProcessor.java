package concurrency.producerconsumerthreading.threadpool;

public class MessageProcessor implements Runnable{
    private final int message;

    public MessageProcessor(int message) {
        this.message = message;
    }


    private void respondToMessage(){
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }


    @Override
    public void run() {
        System.out.println("Thread: " + Thread.currentThread().getName() + " [RECEIVED] Message = " + this.message);
        // simulate response
        respondToMessage();
        System.out.println("Thread: " + Thread.currentThread().getName() + " (DONE) Processing Message = " + this.message);
    }


}
