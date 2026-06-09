package Interface.JDK8;

public interface InterA {
    
    default void show(){
        System.out.println("第二接口");
        System.out.println("默認方法不是抽象方法,所以不強制被重寫,但要重寫的時候要去掉default關鍵字");
    }

}
