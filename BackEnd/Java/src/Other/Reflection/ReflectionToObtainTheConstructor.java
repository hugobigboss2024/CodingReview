package Other.Reflection;

import java.lang.reflect.Constructor;

public class ReflectionToObtainTheConstructor {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException {
        // 反射獲取構造方法

        // Class類中用於獲取構造方法的方法
        Class clazz = Class.forName("Other.Reflection.Student");
        // Constructor<?>[] getConstructors()
        Constructor[] cons = clazz.getConstructors();
        for(Constructor con : cons){
            System.out.println("getConstructors() " + con);
        }
        // Constructor<?>[] getDeclaredConstructors()
        Constructor[] cons1 = clazz.getDeclaredConstructors();
        for(Constructor con : cons1){
            System.out.println("getDeclaredConstructors() " + con);
        }
        // Constructor<T> getConstructor(Class<?>... parameterTypes)
        Constructor cons2 = clazz.getConstructor();
        System.out.println("getConstructor(Class<?>... parameterTypes) " + cons2);
        Constructor cons3 = clazz.getConstructor(String.class, int.class);
        System.out.println("getConstructor(Class<?>... parameterTypes) " + cons3);
        // Constructor<T> getDeclaredConstructor(Class<?>... parameterType)
        Constructor cons4 = clazz.getDeclaredConstructor();
        System.out.println("Constructor<T> getDeclaredConstructor(Class<?>... parameterType) " + cons4);
        Constructor cons5 = clazz.getDeclaredConstructor(String.class, int.class);
        System.out.println("Constructor<T> getDeclaredConstructor(Class<?>... parameterType) " + cons5);

        // Constructor類中用於創建對象的方法
        // T newInstance(Object... initargs)
        // setAccessible(boolean flag)
    }
}
