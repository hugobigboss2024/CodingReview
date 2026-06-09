package API.ObjectDemo;
import com.google.gson.Gson;
import java.util.Arrays;

public class Preson implements Cloneable {
    private String name;
    private int age;
    private int[] yearPay;
    public Preson() {
    }
    public Preson(String name, int age, int[] yearPay) {
        this.name = name;
        this.age = age;
        this.yearPay = yearPay;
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
    public int[] getYearPay() {
        return yearPay;
    }
    public void setYearPay(int[] yearPay) {
        this.yearPay = yearPay;
    }
    @Override
    public String toString() {
        return "Preson [getName()=" + getName() + ", getAge()=" + getAge() + ", getYearPay()="
                + Arrays.toString(getYearPay()) + "]";
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + age;
        result = prime * result + Arrays.hashCode(yearPay);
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
        Preson other = (Preson) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (age != other.age)
            return false;
        if (!Arrays.equals(yearPay, other.yearPay))
            return false;
        return true;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Preson cloned = (Preson) super.clone();
        // 深克隆陣列，而不是指向同一個陣列??
        if (this.yearPay != null) {
            cloned.yearPay = this.yearPay.clone();
        }
        return cloned;    
        /*
        Preson cloned = (Preson) super.clone();
        if (this.yearPay != null) {
            cloned.yearPay = Arrays.copyOf(this.yearPay, this.yearPay.length);
        }
        return cloned;
        */
    }
    
}
