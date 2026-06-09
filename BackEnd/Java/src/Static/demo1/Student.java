package Static.demo1;

public class Student {
    private String name;
    private int age;
    private String gender;

    public static String teacherName;
    public Student(){

    }
    public Student(String name, int age, String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void study(){
        System.out.println(name + "正在學習");
    }
    public void show(){
        System.out.println("姓名:"+name+",年齡:"+age+",性別:"+gender+",老師:"+teacherName);
    }
}
