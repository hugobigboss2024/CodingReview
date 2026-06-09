package Interface.JDK8;

public class test {
    public static void main(String[] args) {
        InterImpl ii = new InterImpl();
        ii.method();
        ii.show();

        Inter.show2();
    }
}
