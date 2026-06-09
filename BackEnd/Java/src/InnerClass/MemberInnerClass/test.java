package InnerClass.MemberInnerClass;

import javax.print.attribute.standard.MediaSize.Other;

public class test {
    public static void main(String[] args) {
        
        Outer.Inner oi = new Outer().new Inner();

        Outer o = new Outer();
        System.out.println(o.getInner1());

        Outer1.Inner oi1 = new Outer1().new Inner();
        oi1.show();
    }
}
