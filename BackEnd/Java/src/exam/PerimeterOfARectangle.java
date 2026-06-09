package exam;

public class PerimeterOfARectangle {
    public static void main(String[] args) {
        
        getLength(5.1, 3.0);
    }

    public static void getLength(double len, double wid) {
        double perimeter = 2 * (len + wid);
        System.out.println("Perimeter of the rectangle: " + perimeter);
    }
}
