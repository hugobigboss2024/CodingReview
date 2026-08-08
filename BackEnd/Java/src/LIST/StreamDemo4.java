package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import API.ObjectDemo.Student;

public class StreamDemo4 {
    public static void main(String[] args) {
        // 方法引用

        Integer[] arr = {3,5,4,1,6,2};

        Arrays.sort(arr, StreamDemo4::subtraction);

        System.out.println(Arrays.toString(arr));
        
        // 引用靜態方法
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "1","2","3","4","5");

        list1.stream()
        .map(Integer::parseInt)
        .forEach(s -> System.out.println("引用靜態方法: " + s));

        // 引用成員方法(其他類,本類,父類)
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "roy","max","boboy","admin","may","tom","oscar","carson","mary");

        list2.stream()
        .filter(new StreamDemo3()::stringJudge) // 其他類
        .forEach(s -> System.out.println("其他類引用成員方法: " + s));

        new StreamDemo4().test1(list2); // 本類(因為在static的main沒法用this,所有我寫在共他方法裡)
        // 父類 // super::方法名 // 引用處不可以是static方法

        // 引用构造方法
        Student stu = new Student("t",1);
        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list3, "roy,15","max,14","boboy,13","admin,20","may,100","tom,40","oscar,35","carson,22","mary,21");

        List<Student> std = list3.stream()
        .map(Student::new)
        .collect(Collectors.toList());

        System.out.println("引用构造方法: " + std);

        // 其他調用方式

        // 1. 使用類名引用成員方法
        list2.stream()
        .map(String::toUpperCase)
        .forEach(s -> System.out.println("使用類名引用成員方法: " + s));

        // 2. 引用數組的构造方法
        ArrayList<Integer> list4 = new ArrayList<>();
        Collections.addAll(list4, 1,2,3,4,5);
        Integer[] arr1 = list4.stream()
        .toArray(Integer[]::new);
        System.out.println("引用數組的构造方法: " + Arrays.toString(arr1));
    }

    public static int subtraction(int num1, int num2){
        return num2 - num1;
    }

    public boolean stringJudge(String s){
        return s.startsWith("m") && s.length() == 3;
    }

    public void test1(ArrayList<String> l){
        l.stream()
        .filter(this::stringJudge) // 本類
        .forEach(s -> System.out.println("本類引用成員方法: " + s));
    }
}
