package Polymorphism;

public class Admin extends Person {
    
    @Override
    public void show(){
        System.out.println("admin MSG:" + getName() + ", " + getAge());
    }
}
