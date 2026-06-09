package Interface.Demo3;

public class test {
    public static void main(String[] args) {
        
        PingPangSporter pps = new PingPangSporter("tom", 18);
        System.out.println(pps.getName() + ", " + pps.getAge());

        pps.study();
        pps.speakEnglish();
    }
}
