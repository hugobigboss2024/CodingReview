package Other.Reflection;

public class WaysToObtainClassObjects {
    public static void main(String[] args) throws ClassNotFoundException {
        // 取得class對象的三種方式

        // Class.forName(“全類名”); //源代碼階段
        Class clazz = Class.forName("Other.Reflection.Student");
        System.out.println(clazz);

        // 類名.class //加載階段
        Class clazz1 = Student.class;
        System.out.println(clazz1);

        // 對象.getClass(); //運行階段
        Student s = new Student();
        Class clazz2 = s.getClass();
        System.out.println(clazz2);

        System.out.println(clazz == clazz1);
        System.out.println(clazz1 == clazz2);

    }
}
