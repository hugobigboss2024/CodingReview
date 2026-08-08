package Other.DynamicProxy;

public class Demo1 implements Dynamic{
    private String name;

    public Demo1() {
    }

    public Demo1(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void Do(String something){
        System.out.println(this.name + " : " + something);
    }

    @Override
    public String toDo(){
        System.out.println(this.name + " : to do something" );
        return "think";
    }

    @Override
    public String toString() {
        return "Demo1 [name=" + name + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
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
        Demo1 other = (Demo1) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
    
}
