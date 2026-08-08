package MultithreadingDemo;

public class Consumers extends Thread{
    // 消費者 
    @Override
    public void run() {
        while (true) {
            synchronized(Desk.lock){
                if(Desk.count == 0){
                    break;
                }else{
                    if(Desk.Flag == 0){
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                    }else{
                        Desk.count--;
                        System.out.println("Consumers can run " + Desk.count + "times");
                        Desk.lock.notifyAll();
                        Desk.Flag = 0;
                    }
                }
            }
        }
    }
    
    
}
