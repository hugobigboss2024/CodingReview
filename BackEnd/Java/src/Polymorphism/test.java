package Polymorphism;

public class test {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("tom");
        s.setAge(20);
        Teacher t = new Teacher();
        t.setName("mary");
        t.setAge(30);
        Admin a = new Admin();
        a.setName("oscar");
        a.setAge(40);
        register(s);
        register(t);
        register(a);
        /*
        student MSG:tom, 20
        teacher MSG:mary, 30
        admin MSG:oscar, 40
        */
        
    }
    public static void register(Person p){
        p.show();

    }
}
