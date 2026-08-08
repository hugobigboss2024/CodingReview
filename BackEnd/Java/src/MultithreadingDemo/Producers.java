package MultithreadingDemo;

public class Producers extends Thread{
    // 生產者
    @Override
    public void run() {
        while (true) {
            synchronized(Desk.lock){
                if(Desk.count == 0){
                    break;
                }else{
                    if(Desk.Flag == 1){
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                    }else{
                        System.out.println("Consumers run + 1");
                        Desk.Flag = 1;
                        Desk.lock.notifyAll();
                    }
                }
            }
        }
    }
    
    
}
