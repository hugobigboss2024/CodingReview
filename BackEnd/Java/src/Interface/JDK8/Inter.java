package Interface.JDK8;

public interface Inter {
    
    // 接口可以定義有方法體的方法
    default void show(){
        System.out.println("第一接口");
        System.out.println("默認方法不是抽象方法,所以不強制被重寫,但要重寫的時候要去掉default關鍵字");
    }

    // 接口中定義靜態方法"implements後也不可以被重寫"
    static void show2(){
        System.out.println("接口中定義靜態方法,需要用static修飾,implements後也不可以被重寫");
    }

    // 為默認方法服務
    private void show3(){
        System.out.println("為默認方法服務");

    }

    // 為靜態方法服務
    private static void show4(){
        System.out.println("為靜態方法服務,比如show2()");

    }

    public abstract void method();
}
