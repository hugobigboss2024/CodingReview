package Other.DynamicProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class ProxyDemo {

    public static Dynamic createProxy(Demo1 d){
        
        Dynamic d1 = (Dynamic)Proxy.newProxyInstance(
            ProxyDemo.class.getClassLoader(),
             new Class[]{Dynamic.class},
              new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable{
                if("Do".equals(method.getName())){
                    System.out.println("help 1 ");
                }else if("toDo".equals(method.getName())){
                    System.out.println("help 2 ");
                }
                return method.invoke(d, args);
            }
        });
        return d1;
    }
}
