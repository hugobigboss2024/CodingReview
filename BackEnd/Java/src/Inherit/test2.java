package Inherit;
public class test2{
    public static void main(String[] args) {
        Student z = new Student();
        z.show1();
        z.show2();

    }
}

class Person {
    String name = "Fu";
    String hobby = "飲茶";

    public void eat() {
        System.out.println("吃飯");
    }
    public void drink() {
        System.out.println("喝水");
    }
}

class Student extends Person {
    String name = "Zi";
    String hobby = "打機";

    public void show1() {
        // 打印Zi
        System.out.println(name);
        // 打印Fu
        System.out.println(super.name);
        // 打印飲茶
        System.out.println(super.hobby);
        // 打印打機
        System.out.println(hobby);
    }

    public void show2() {
        eat();
        drink();
    }
}