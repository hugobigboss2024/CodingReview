package InnerClass.LocalInnerClass;

public class Outer {
    int b = 20;
    


    public void show(){
        int a = 10;

        class Inner{
            String name;
            int age;

            public void method(){
                System.out.println("not static");
                System.out.println(a);
                System.out.println(b);
            }
            public static void method2(){
                System.out.println("static");
            }

        }

        Inner i = new Inner();
        System.out.println(i.name + ", " + i.age);
        i.method();
        Inner.method2();
    }
}
