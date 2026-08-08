package MultithreadingDemo;

import java.util.concurrent.ArrayBlockingQueue;

public class Producers1 extends Thread{

    ArrayBlockingQueue<String> queue;

    public Producers1(ArrayBlockingQueue<String> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
       while (true) {
        try {
            queue.put("something");
            System.out.println("something + 1");
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
       }
    }
    
}
