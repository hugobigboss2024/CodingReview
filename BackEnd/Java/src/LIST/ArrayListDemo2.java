package LIST;
import java.util.ArrayList;
import exam.TwoObjectArrays.Student;

public class ArrayListDemo2{
    public static void main(String[] args) {
        
        ArrayList<String> list = new ArrayList<>();

        list.add("tom");
        list.add("peter");
        list.add("mary");
        list.add("coco");

        System.out.print("[");
        for(int i = 0; i < list.size(); i++){
            if (i == list.size() - 1) {
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i) + ", ");
            }
        }
        System.out.print("]");


        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        System.out.print("[");
        for(int i = 0; i < list.size(); i++){
            if (i == list1.size() - 1) {
                System.out.print(list1.get(i));
            }else{
                System.out.print(list1.get(i) + ", ");
            }
        }
        System.out.print("]");


        ArrayList<Student> l = new ArrayList<>();

        Student s1 = new Student(0, "tom", 12);
        Student s2 = new Student(1, "peter", 13);
        Student s3 = new Student(2, "mary", 14);
        Student s4 = new Student(3, "coco", 15);

        l.add(s1);
        l.add(s2);
        l.add(s3);
        l.add(s4);

        System.out.println();
        for(int i = 0; i < list.size(); i++){
            Student stu = l.get(i);
            System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
        }
        
        
    }
}