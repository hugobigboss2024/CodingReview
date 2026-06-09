package Inherit;
import java.util.Objects;
public class OverrideDemo1 {
    public static void main(String[] args) {
        Student s = new Student("tom", 20, "null");
        
        
    }
}

class Person {
    private String name;
    private int age;
    private String hobby;

    public Person() {
    }
    public Person(String name, int age, String hobby) {
        this.name = name;
        this.age = age;
        this.hobby = hobby;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getHobby() {
        return hobby;
    }
    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public void eat() {
        System.out.println("吃飯");
    }
    public void drink() {
        System.out.println("喝水");
    }
}

class Student extends Person {
    private String name;
    private int age;
    private String hobby;

    public Student() {
    }
    public Student(String name, int age, String hobby) {
        this.name = name;
        this.age = age;
        this.hobby = hobby;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getHobby() {
        return hobby;
    }
    public void setHobby(String hobby) {
        this.hobby = hobby;
    }
    

    @Override
    public void eat() {
        System.out.println("吃麵包");
    }
    @Override
    public void drink() {
        System.out.println("喝牛奶");
    }

    // 常用的重寫方法
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", hobby='" + hobby + '\'' +
                '}';
    }
    @Override
    public int hashCode(){
        return Objects.hash(getName(), getAge(), getHobby());
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return getAge() == student.getAge() && 
               Objects.equals(getName(), student.getName()) && 
               Objects.equals(getHobby(), student.getHobby());
    }
    

}
