package LIST;

import java.util.Comparator;
import java.util.Objects;
import java.util.TreeSet;

public class TreeSetDemo1 {
    public static void main(String[] args) {
        // TreeSet

        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(9);
        ts.add(7);
        ts.add(2);
        ts.add(3);
        ts.add(1);
        ts.add(6);

        ts.forEach((i) -> System.out.println(i));

        Student s1 = new Student("tom", 18);
        Student s2 = new Student("may", 19);
        Student s3 = new Student("lwo", 20);
        Student s4 = new Student("tom", 18);

        TreeSet<Student> ts1 = new TreeSet<>();
        //TreeSet<Student> ts1 = new TreeSet<>(Comparator.comparingInt(Student::getAge));

        ts1.add(s1);
        ts1.add(s2);
        ts1.add(s3);
        ts1.add(s4);

        System.out.println(ts1);

        TreeSet<String> ts2 = new TreeSet<>((String o1, String o2) -> {
                int i = o1.length() - o2.length();
                i = i == 0 ? o1.compareTo(o2) : i;
                return i;
        });
        
        ts2.add("c");
        ts2.add("ab");
        ts2.add("df");
        ts2.add("qwer");

        System.out.println(ts2);
    }
}
class Student implements Comparable<Student>{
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
    @Override
    public int compareTo(Student o) {
        return this.getAge() - o.getAge();     
    }
    
    
}

