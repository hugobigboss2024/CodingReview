package Static.UtilityClass;
import java.util.ArrayList;
public class test {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(ArrayUtil.printArr(arr));
        System.out.println(ArrayUtil.getAverage(arr));

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 20, "M"));
        students.add(new Student("Bob", 22, "F"));
        students.add(new Student("Charlie", 21, "M"));

        System.out.println(StudentUtil.getMaxAge(students));
    }
}
