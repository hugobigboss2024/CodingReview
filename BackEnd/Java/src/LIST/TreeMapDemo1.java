package LIST;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapDemo1 {
    public static void main(String[] args) {
        // TreeMap

        TreeMap<Integer,String> tm1 = new TreeMap<>((o1, o2) -> o2 -o1); //Comparator
        tm1.put(5, "cp");
        tm1.put(2, "ph");
        tm1.put(3, "fd");
        tm1.put(4, "gf");

        System.out.println("Comparator: " + tm1);

        TreeMap<Student,String> tm2 = new TreeMap<>();

        Student s1 = new Student("tom", 18);
        Student s2 = new Student("mandy", 28);
        Student s3 = new Student("leo", 38);

        tm2.put(s1, "tc");
        tm2.put(s2, "tm");
        tm2.put(s3, "tsw");

        System.out.println("Comparable: " + tm2);

        String s = "aababcabcdabcde";

        TreeMap<Character,Integer> tm3 = new TreeMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(tm3.containsKey(c)){
                int count = tm3.get(c);
                count++;
                tm3.put(c, count);
            }else{
                tm3.put(c, 1);
            }
        }
        System.out.println(tm3);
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
    @Override
    public int compareTo(Student o) {
        int i = this.getAge() - o.getAge();
        i = i == 0 ? this.getName().compareTo(o.getName()) : i;
        return i;
    }
    
}
