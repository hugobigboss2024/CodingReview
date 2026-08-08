package LIST;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo1 {
    public static void main(String[] args) {
        // Collection

        Collection<String> coll = new ArrayList<>();
        Collection<String> coll1 = new ArrayList<>();
        // boolean add(E e)
        coll.add("andy");
        System.out.println(coll);
        coll1.add("andy");
        coll1.add("boby");
        coll1.add("carson");
        coll1.add("daniel");
        // void clear()
        coll.clear();
        System.out.println(coll);
        // boolean remove(E e)
        coll1.remove("andy");
        System.out.println(coll1);
        // boolean contains(Object obj)
        System.out.println(coll1.contains("boby"));
        // boolean isEmpty()
        System.out.println(coll.isEmpty());
        System.out.println(coll1.isEmpty());
        // int size()
        System.out.println(coll1.size());

        Collection<Student> cs = new ArrayList<>();
        Student s1 = new Student("boby", 20);
        Student s2 = new Student("carson", 21);
        Student s3 = new Student("daniel", 22);
        cs.add(s1);
        cs.add(s2);
        cs.add(s3);
        Student s4 = new Student("boby", 20);
        System.out.println(cs.contains(s4));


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
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + age;
        return result;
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