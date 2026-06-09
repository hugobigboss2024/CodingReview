package InnerClass.StaticInnerClass;

public class Outer {
    int a = 10;
    static int b = 20;

    static class Inner{
        public void show1(){
            Outer o = new Outer();
            System.out.println("調用非靜態方法");
            System.out.println(o.a);
            System.out.println(b);
        }

        public static void show2(){
            Outer o = new Outer();
            System.out.println("調用靜態方法");
            System.out.println(o.a);
            System.out.println(b);
        }
    }
}
