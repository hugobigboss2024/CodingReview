package Interface.JDK8;

public class InterImpl implements Inter, InterA {

    @Override
    public void method() {
        System.out.println("這是重寫的抽象方法");
        
    }
    
    @Override
    public void show() {
        System.out.println("重寫的時候要去掉default關鍵字(不是在interface的方法去掉,是在子類重寫方法的時候去掉)");
    }
}
