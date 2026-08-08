package API.ObjectDemo;

public class Student implements Cloneable {
    private String name;
    private int age;
    public Student() {
    }
    public Student(String str) {
        // 給StreamDemo4.java用的引用构造方法
        String[] arr = str.split(",");
        this.name = arr[0];
        this.age = Integer.parseInt(arr[1]);
    }
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public String toString() {
        return "Student [Name=" + getName() + ", Age=" + getAge() + "]";
    }
    // @Override
    // public int hashCode() {
    //     final int prime = 31;
    //     int result = 1;
    //     result = prime * result + ((name == null) ? 0 : name.hashCode());
    //     result = prime * result + age;
    //     return result;
    // }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Student other = (Student) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (age != other.age)
            return false;
        return true;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
        /*
        手動建立新物件，這樣就是深克隆
        return new Student(this.name, this.age);
        */
       /*
       Student cloned = (Student) super.clone();  
       如果有 List、Map 等引用型別，要手動複製
       例如：
       if (this.courses != null) {
           cloned.courses = new ArrayList<>(this.courses);
        }   
        return cloned;
       */
    }
    
    
}
