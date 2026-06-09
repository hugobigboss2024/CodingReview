package InnerClass.MemberInnerClass;

public class Outer {
    String name;



    class Inner{
        static int a = 10;

    }

    private class Inner1{

    }


    public Inner1 getInner1(){
        return new Inner1();
    }
}
