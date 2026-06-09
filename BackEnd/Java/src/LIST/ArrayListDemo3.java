package LIST;
import java.util.ArrayList;
import java.util.Scanner;
import exam.TwoObjectArrays.Student;

import exam.TwoObjectArrays.Student;
public class ArrayListDemo3 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 3; i++){
            Student stu = new Student();
            int id = i;
            System.out.println("input name");
            String name = sc.next();
            System.out.println("input age");
            int age = sc.nextInt();

            stu.setId(id);
            stu.setName(name);
            stu.setAge(age);

            list.add(stu);

        }
        System.out.println(list.size());

        for(int i = 0; i < list.size(); i++){
            Student stu = list.get(i);
            System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
        }
    }
}
