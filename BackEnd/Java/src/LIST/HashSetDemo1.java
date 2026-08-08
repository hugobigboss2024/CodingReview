package LIST;

import java.util.HashSet;
import java.util.Objects;

public class HashSetDemo1 {
    public static void main(String[] args) {
        // HashSet

        Student s1 = new Student("tom", 20);
        Student s2 = new Student("tom", 20);
        Student s3 = new Student("mary", 20);
        Student s4 = new Student("may", 21);
        Student s5 = new Student("leo", 22);

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        HashSet<Student> hs = new HashSet<>();
        System.out.println(hs.add(s1));
        System.out.println(hs.add(s2));
        System.out.println(hs.add(s3));
        System.out.println(hs.add(s4));
        System.out.println(hs.add(s5));

        System.out.println(hs);
    }
}
class Student{
    private String name;
    private int age;
    public Student() {
    }
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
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
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Student other = (Student) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (age != other.age)
            return false;
        return true;
    }
    
}
