package Static.demo1;

public class test {
    public static void main(String[] args) {
        Student s1 = new Student("tom",18,"M");
        Student s2 = new Student("mary",19,"F");
        // s1.teacherName = "oscar";
        Student.teacherName = "oscar";

        s1.show();
        s1.study();
        s2.show();
        s2.study();

    }
}
