package Interface.Demo3;

public class PingPangCoach extends Coach implements English {

    public PingPangCoach() {
    }

    public PingPangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println("ping pang coach teach ......");
        
    }

    @Override
    public void speakEnglish() {
        System.out.println("ping pang coach speak english");
        
    }
    
    
    
}
