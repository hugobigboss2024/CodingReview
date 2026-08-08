package ExceptionDemo;

public class GirlFriend {
    private String name;
    private int age;
    public GirlFriend() {
    }
    public GirlFriend(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "GirlFriend [name=" + name + ", age=" + age + "]";
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + age;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        GirlFriend other = (GirlFriend) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (age != other.age)
            return false;
        return true;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        int len = name.length();
        if(len <3 || len > 10){
            // throw new RuntimeException();
            throw new NameFormatException(name + "name length error (name length: 3-10)");
        }
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age < 18 || age > 40){
            // throw new RuntimeException();
            throw new AgeFormatException(name + "age number error(need: 18-40)");
        }
        this.age = age;
    }
    
}
