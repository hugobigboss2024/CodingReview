package exam.TwoObjectArrays;
import java.util.Scanner;
public class InPutOrders {
    public static void main(String[] args) {

        Car[] cars = new Car[3];
        
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < cars.length; i++) {
            Car car = new Car();
            System.out.println("Enter model of the car:");
            String model = sc.nextLine();
            car.setModel(model);
            System.out.println("Enter price of the car:");
            double price = sc.nextDouble();
            car.setPrice(price);
            sc.nextLine(); 
            System.out.println("Enter color of the car:");
            String color = sc.nextLine();
            car.setColor(color);
            cars[i] = car;
        }

        for (int i = 0; i < cars.length; i++) {
            System.out.println("Car " + (i + 1) + ":");
            System.out.println("Model: " + cars[i].getModel());
            System.out.println("Price: " + cars[i].getPrice());
            System.out.println("Color: " + cars[i].getColor());
            System.out.println();
        }

    }
}
