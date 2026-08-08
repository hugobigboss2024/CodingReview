package Other.Reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionToGetMemberMethods {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
        // 反射獲取成員方法

        // Class類中用於獲取成員方法的方法
        Class clazz1 = Class.forName("Other.Reflection.Student");
        // Method[] getMethods()
        Method[] m1 = clazz1.getMethods();
        for(Method m : m1){
            System.out.println("Method[] getMethods() " + m);
        }
        // Method[] getDeclaredMethods()
        Method[] m2 = clazz1.getDeclaredMethods();
        for(Method m : m2){
            System.out.println("Method[] getDeclaredMethods() " + m);
        }
        // Method getMethod(String name, Class<?>... parameterTypes)
        Method m3 = clazz1.getMethod("sleep");
        System.out.println("Method getMethod(String name, Class<?>... parameterTypes) " + m3);
        // Method getDeclaredMethod(String name, Class<?>... parameterTypes)
        Method m4 = clazz1.getDeclaredMethod("eat");
        System.out.println("Method getDeclaredMethod(String name, Class<?>... parameterTypes) " + m4);

        // Method類中用於創建對象的方法
        // Object invoke(Object obj, Object... args)
        Student s = new Student();
        m4.setAccessible(true);
        m3.invoke(s);
        m4.invoke(s);
    }
}
