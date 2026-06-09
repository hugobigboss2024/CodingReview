package exam.StudentManagementSystem;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public static void startStudentSystem() {

        ArrayList<Student> students = new ArrayList<>();

        loop:while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("----------Welcome to the Student Management System----------");
            System.out.println("1: Add Student");
            System.out.println("2: Delete Student");
            System.out.println("3: Modify Student");
            System.out.println("4: Query Student");
            System.out.println("5: Exit");
            System.out.println(" Please enter your selection. ");
            String choose = sc.next();
            switch(choose){
                case "1" -> addStudent(students);
                case "2" -> deleteStudent(students);
                case "3" -> modifyStudent(students);
                case "4" -> queryStudent(students);
                case "5" -> {System.out.println("Exit");
                    break loop;
                }
                default -> System.out.println("Invalid selection. Please try again.");
            }
        }
    }

    public static void addStudent(ArrayList<Student> students){
        Student student = new Student();
        Scanner sc = new Scanner(System.in);
        String id = null;
        while (true) {
            System.out.println("Please enter the student ID: ");
            id = sc.next();
            boolean isExist = isIdExist(students, id);
            if(isExist){
                System.out.println("The student ID already exists. Please enter a different ID. ");
            }else{
                student.setId(id);
                break;
            }
        }
        System.out.println("Please enter the student name: ");
        String name = sc.next();
        student.setName(name);
        System.out.println("Please enter the student age: ");
        int age = sc.nextInt();
        student.setAge(age);
        System.out.println("Please enter the student address: ");
        String address = sc.next();
        student.setAddress(address);
        students.add(student);
        System.out.println("Student added successfully. ");
    }

    public static void deleteStudent(ArrayList<Student> students){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the student ID to delete: ");
        String id = sc.next();
        int index = getIndex(students, id);
        if(index >= 0){
            students.remove(index);
            System.out.println("ID " + index +" Student deleted successfully. ");
        }else{
            System.out.println("Student not found. ");
        }
    }

    public static void modifyStudent(ArrayList<Student> students){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the student ID to modify: ");
        String id = sc.next();
        int index = getIndex(students, id);
        if(index == -1){
            System.out.println("Student not found. ");
            return;
        }
        Student student = students.get(index);
        System.out.println("Please enter the new student name: ");
        String name = sc.next();
        student.setName(name);
        System.out.println("Please enter the new student age: ");
        int age = sc.nextInt();
        student.setAge(age);
        System.out.println("Please enter the new student address: ");
        String address = sc.next();
        student.setAddress(address);
        System.out.println("Student information updated successfully. ");
    }

    public static void queryStudent(ArrayList<Student> students){
        if(students.size() == 0){
            System.out.println("提示當前沒有學生訊息, 請添加後再查詢");
            return;
    }else{
            System.out.println("學生ID\t學生姓名\t學生年齡\t學生地址");
            for(int i = 0; i < students.size(); i++){
                Student student = students.get(i);
                System.out.println(student.getId() + "\t" + student.getName() + "\t" + student.getAge() + "\t" + student.getAddress());
            }
        }
    }

    public static boolean isIdExist(ArrayList<Student> students, String id){
        for(int i = 0; i < students.size(); i++){
            Student student = students.get(i);
            if(student.getId().equals(id)){
                return true;
            }
        }
        return false;
    }

    public static int getIndex(ArrayList<Student> students, String id){
        for(int i = 0; i < students.size(); i++){
            Student student = students.get(i);
            if(student.getId().equals(id)){
                return i;
            }
        }
        return -1;
    }

}