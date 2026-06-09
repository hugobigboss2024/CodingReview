public class objectPhone {
    public static void main(String[] args) {
        phone p = new phone();
        p.brand = "samsung";
        p.price = 21000.00;
        System.out.println("Brand: " + p.brand);
        System.out.println("Price: " + p.price);
        p.call();
        p.message();
    }
}
