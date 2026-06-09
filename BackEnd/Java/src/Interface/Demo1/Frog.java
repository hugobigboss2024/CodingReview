package Interface.Demo1;

public class Frog extends Animal implements Swim {

    public Frog() {
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("Frog Eat Insect");
        
    }

    @Override
    public void swim() {
        System.out.println("breaststroke");
        
    }
    
    
}
