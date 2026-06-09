package Interface.Demo3;

public class PingPangSporter extends Sporter implements English {

    

    public PingPangSporter() {
    }

    public PingPangSporter(String name, int age) {
        super(name, age);
    }

    @Override
    public void study() {
        System.out.println("ping pang sporter study");
        
    }

    @Override
    public void speakEnglish() {
        System.out.println("ping pang sporter spak english");
        
    }
    
    
}
