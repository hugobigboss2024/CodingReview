package Interface.Demo1;

public class Dog extends Animal implements Swim {

    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("Dog Eat Bones");
        
    }

    @Override
    public void swim() {
        System.out.println("dog swimming");
        
    }
    
    
}
