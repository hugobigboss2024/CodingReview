public class ConstructorDemo {
    private String name;
    private int age;
    private String city;
    // Constructor快速生成: 在vsscode中输入ctor, 然后按tab键, 就会自动生成一个空参构造器

    // 空参构造器
    public ConstructorDemo() {
        this.name = "Unknown";
        this.age = 0;
        this.city = "Unknown";
    }
    // 带参构造器
    public ConstructorDemo(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }
    public void setName(String name) {//  空参构造器和带参构造器都可以使用set方法来设置属性值
        this.name = name;
    }
    public void setAge(int age) {//  空参构造器和带参构造器都可以使用set方法来设置属性值
        this.age = age;
    }
    public void setCity(String city) {//  空参构造器和带参构造器都可以使用set方法来设置属性值
        this.city = city;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getCity() {
        return city;
    }

    public static void main(String[] args) {
        // 使用空参构造器创建对象
        ConstructorDemo person1 = new ConstructorDemo();
        person1.setName("John");
        person1.setAge(25);
        person1.setCity("Los Angeles");
        System.out.println("Person 1: " + person1.getName() + ", " + person1.getAge() + ", " + person1.getCity());

        // 使用带参构造器创建对象
        ConstructorDemo person2 = new ConstructorDemo("Alice", 30, "New York");
        System.out.println("Person 2: " + person2.getName() + ", " + person2.getAge() + ", " + person2.getCity());
    }
}
