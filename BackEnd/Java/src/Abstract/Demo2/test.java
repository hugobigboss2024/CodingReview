package Abstract.Demo2;

public class test {
    public static void main(String[] args) {
        
        Frog f = new Frog("frog", 1);

        System.out.println(f.getName() + ", " + f.getAge());

        f.drink();
        f.eat();
    }
}
