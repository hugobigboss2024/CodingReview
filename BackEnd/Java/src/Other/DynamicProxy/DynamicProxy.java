package Other.DynamicProxy;

public class DynamicProxy {
    public static void main(String[] args) {
        // 動態代理
        Demo1 d = new Demo1("tom");
        Dynamic p = ProxyDemo.createProxy(d);

        p.Do("run");
        String result = p.toDo();
        System.out.println(result);
    }
}
