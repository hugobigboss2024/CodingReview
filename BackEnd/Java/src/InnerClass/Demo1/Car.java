package InnerClass.Demo1;

public class Car {
    String name;
    int age;
    String color;

    public void show(){
        System.out.println(name);

        Engine e  = new Engine();
        System.out.println(e.engineName);
    }


    class Engine{
        String engineName;
        int engineAge;

        public void show(){
            System.out.println(engineName);
            System.out.println(name);
        }
    }
    
}
