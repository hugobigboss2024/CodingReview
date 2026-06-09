package API.ObjectDemo;
import com.google.gson.Gson;
public class ObjectDemo1 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Object obj = new Object();
        // public String toString()
        String str1 = obj.toString();
        System.out.println(str1);
        Student s1 = new Student("tom", 20);
        Student s2 = new Student("tom", 20);
        Student s3 = new Student("may", 30);
        Student s4 = new Student();
        // 沒有重寫toString()時, API.ObjectDemo.Student@54bedef2
        System.out.println(s1.toString());
        // public boolean equals(Object obj)
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));

        String s = "abc";
        StringBuilder sb = new StringBuilder("abc");
        System.out.println(s.equals(sb));
        System.out.println(sb.equals(s));
        System.out.println(s.equals(sb.toString()));
        System.out.println(sb.toString().equals(s));
        // protected Object clone(int a)
        // 類的class要implements Cloneable再重寫clone方法
        // 如果類沒有implements Cloneable,重寫clone方法也沒用
        // 在方法裹用clone方法還要throws CloneNotSupportedException
        // clone重寫只寫"return super.clone();"是深淺克隆,是深克隆
        Student s5 = (Student) s1.clone();
        // 當你用字符串連接 + 或 System.out.println() 印出物件時，Java 會自動呼叫 toString() 方法。
        System.out.println(s1 + ", " + s5);
        System.out.println(s5.toString());
        // 使用Gson在lib加上gson.jar
        Gson g = new Gson();
        // 轉成json數據
        String ss = g.toJson(s1);
        System.out.println(ss);
        // json轉成obbject
        s4 = g.fromJson(ss, Student.class);

    }
}
