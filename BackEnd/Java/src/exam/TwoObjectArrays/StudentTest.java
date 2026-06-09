package exam.TwoObjectArrays;

public class StudentTest {
    // 1.加学生對象時進行學號的唯一性判斷
    // 2.加完學生對象後，打印所有學生信息
    // 3.通過學號刪除學生對象,如果學號存在則刪除，否則提示學號不存在
    // 4.刪除完學生對象後，打印所有學生信息
    // 5.查詢id為"2"的學生信息，如果存在則age+1
    public static void main(String[] args) {
        
        Student[] students = new Student[3];

        Student s1 = new Student(1, "tom", 18);
        Student s2 = new Student(2, "jerry", 19);
        Student s3 = new Student(3, "jack", 20);

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        // 1.
        Student s4 = new Student(2, "rose", 21);

        boolean flag = contains(students, s4.getId());
        if (flag) {
            System.out.println("學號已存在");
        } else {
            int count = getCount(students);
            if(count == students.length) {
                Student[] newArr = creatNewArr(students);
                newArr[count] = s4;
            } else {
                students[count] = s4;
            }
        }

        // 2.
        print(students);

        // 3.
        int index = getIndex(students, 4);
        System.out.println(index);
        if (index != -1) {
            students[index] = null;
            // 4.
            print(students);
        } else {
            System.out.println("學號不存在");
        }

        // 5.
        index = getIndex(students, 2);
        if (index != -1) {
            Student stu = students[index];
            stu.setAge(stu.getAge() + 1);
            print(students);
        }else {
            System.out.println("學號不存在");
        }

    }

    public static int getIndex(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            Student stu = students[i];
            if(stu != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static void print(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            Student stu = students[i];
            if (stu != null) {
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }
        }
    }

    public static Student[] creatNewArr(Student[] students) {
        Student[] newArr = new Student[students.length + 1];
        for (int i = 0; i < students.length; i++) {
            newArr[i] = students[i];
        }
        return newArr;
    }

    public static int getCount(Student[] students) {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return count;
    }

    public static boolean contains(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            Student stu = students[i];
            if(stu != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return true;
                }
            }
        }
        return false;
    }
}
