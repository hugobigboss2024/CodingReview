package API.ObjectDemo;

import java.util.Objects;

public class ObjectDemo2 {
    public static void main(String[] args) {
        // objecets
        Student s1 = new Student("tom", 20);
        Student s2 = new Student("tom", 20);
        Student s3 = new Student("may", 30);
        Student s4 = null;

        System.out.println(Objects.equals(s3, s4));
        System.out.println(Objects.isNull(s4));
        System.out.println(Objects.nonNull(s3));

    }
}
