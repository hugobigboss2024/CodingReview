package ExceptionDemo;

public class ExceptionDemo1 {
    public static void main(String[] args) {
        
        Student[] arr = new Student[3];
        String name = arr[0].getName();// ExceptionDemo.Student.getName()" because "arr[0]" is null
        System.out.println(name); 
        /*
        Exception in thread "main" java.lang.NullPointerException: Cannot invoke "ExceptionDemo.Student.getName()" because "arr[0]" is null
        */
        Student2 stu = new Student2("tom,18");
        System.out.println(stu);
        /*
        Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1
        at ExceptionDemo.Student2.<init>(Student2.java:11)
        at ExceptionDemo.ExceptionDemo1.main(ExceptionDemo1.java:12)
        */
        Student s1 = new Student();
        s1.setAge(100);
        /*
        Exception in thread "main" java.lang.RuntimeException
        at ExceptionDemo.Student.setAge(Student.java:25)
        at ExceptionDemo.ExceptionDemo1.main(ExceptionDemo1.java:20)
        */
    }
}
