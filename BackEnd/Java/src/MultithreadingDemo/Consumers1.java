package MultithreadingDemo;

import java.util.concurrent.ArrayBlockingQueue;

public class Consumers1 extends Thread{

    ArrayBlockingQueue<String> queue;

    public Consumers1(ArrayBlockingQueue<String> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
        try {
            String something = queue.take();
            System.out.println(something);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
       }
    }
    
}
