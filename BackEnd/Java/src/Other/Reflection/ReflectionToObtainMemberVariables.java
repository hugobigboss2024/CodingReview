package Other.Reflection;

import java.lang.reflect.Field;

public class ReflectionToObtainMemberVariables {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        // 反射獲取成員變量
        
        // Class類中用於獲取成員變量的方法
        Class clazz1 = Class.forName("Other.Reflection.Student");
        // Field[] getFields()
        Field[] f1 = clazz1.getFields();
        for(Field f : f1){
            System.out.println("Field[] getFields() " + f);
        }
        // Field[] getDeclaredFields()
        Field[] f2 = clazz1.getDeclaredFields();
        for(Field f : f2){
            System.out.println("Field[] getDeclaredFields() " + f);
        }
        // Field getField(String name)
        Field f3 = clazz1.getField("gender");
        System.out.println("Field getField(String name) " + f3);
        // Field getDeclaredField(String name)
        Field f4 = clazz1.getDeclaredField("name");
        System.out.println("Field getDeclaredField(String name) " + f3);

        // Field類中用於創建對象的方法
        // void set(Object obj, Ovject value)
        Student s = new Student("tom", 18);
        f4.setAccessible(true);
        f4.set(s, "may");
        System.out.println(s);
        // Object get(Object obj)
        Object value = f4.get(s);
        System.out.println(value);
    }
}
