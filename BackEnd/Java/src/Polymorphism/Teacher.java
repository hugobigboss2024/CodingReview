package Polymorphism;

public class Teacher extends Person {
    
    @Override
    public void show(){
        System.out.println("teacher MSG:" + getName() + ", " + getAge());
    }
}
