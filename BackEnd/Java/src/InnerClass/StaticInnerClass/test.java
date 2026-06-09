package InnerClass.StaticInnerClass;

import javax.print.attribute.standard.MediaSize.Other;

public class test {
    public static void main(String[] args) {
        
        Outer.Inner oi = new Outer.Inner();
        oi.show1();
        
        Outer.Inner.show2();
    }
}
