package Polymorphism;

public class Student extends Person {
    

    @Override
    public void show(){
        System.out.println("student MSG:" + getName() + ", " + getAge());
    }
}
