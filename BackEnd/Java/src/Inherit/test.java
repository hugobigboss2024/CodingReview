package Inherit;
public class test{
    public static void main(String[] args) {
        Zi zi = new Zi();
        zi.show();

    }
}

class Ye {
    String name = "Ye";
}

class Fu extends Ye {
    String name = "Fu";
}

class Zi extends Fu {
    String name = "Zi";

    public void show() {
        String name = "ziFu";
        System.out.println(name); 
        System.out.println(this.name); 
        System.out.println(super.name); 
    }
}