package exam.TwoObjectArrays;

public class Test {
    public static void main(String[] args) {
        Product[] products = new Product[3];

        Product g1 = new Product("001", "phone", 2999.99, 10);
        Product g2 = new Product("002", "computer", 4999.99, 5);
        Product g3 = new Product("003", "tablet", 1999.99, 20);

        products[0] = g1;
        products[1] = g2;
        products[2] = g3;

        for (int i = 0; i < products.length; i++) {
            System.out.println("id: " + products[i].getId() + ", name: " + products[i].getName() + ", price: " + products[i].getPrice() + ", count: " + products[i].getCount());
        }

    }
}
