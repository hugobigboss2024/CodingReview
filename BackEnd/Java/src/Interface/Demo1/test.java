package Interface.Demo1;

public class test {
    public static void main(String[] args) {
        
        Frog f = new Frog("frog", 1);

        System.out.println(f.getName() + ", " + f.getAge());

        f.eat();
        f.swim();

        Dog d = new Dog("dog",2);
        Rabbit r = new Rabbit("rabbit", 3);

        System.out.println(d.getName() + ", " + d.getAge());
        d.eat();
        d.swim();
        System.out.println(r.getName() + ", " + r.getAge());
        r.eat();
    }
}
