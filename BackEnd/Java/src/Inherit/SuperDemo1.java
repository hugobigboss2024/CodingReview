package Inherit;

public class SuperDemo1 {
    public static void main(String[] args) {
        Student s = new Student();
        Student s1 = new Student("tom", 20);
        System.out.println(s1.name + ", " + s1.age);

        /*
        添加依賴：這不是 Java 的標準庫，必須在 Maven 中加入依賴
        <dependency>
            <groupId>org.openjdk.jol</groupId>
            <artifactId>jol-core</artifactId>
            <version>0.17</version>
        </dependency>
        這段代碼使用的是 JOL (Java Object Layout) 工具，這是一個專門用來分析 Java 對象在內存中佈局（Memory Layout）的第三方庫。
        ClassLayout layout = ClassLayout.porseInstance(s1);
        System.out.println(layout.toPrintable());
        */
        


    }
    
}

class Person{
    String name;
    int age;

    public Person(){
        System.out.println("person");

    }
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }
}
class Student extends Person{
    
    public Student(){
        super();
        System.out.println("Student");

    }
    public Student(String name, int age){
        super(name, age);
    }
}
