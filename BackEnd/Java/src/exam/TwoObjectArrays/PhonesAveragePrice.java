package exam.TwoObjectArrays;

public class PhonesAveragePrice {
    public static void main(String[] args) {
        Phone[] phones = new Phone[3];

        Phone phone1 = new Phone("Apple", 1000, "Black");
        Phone phone2 = new Phone("Samsung", 800, "White");
        Phone phone3 = new Phone("Google", 600, "Silver");

        phones[0] = phone1;
        phones[1] = phone2;
        phones[2] = phone3;

        int totalPrice = 0;

        for (int i = 0; i < phones.length; i++) {
            Phone phone = phones[i];
            totalPrice += phone.getPrice();
            
        }

        // double averagePrice = totalPrice * 1.0 / phones.length;

        int averagePrice = totalPrice / phones.length;

        System.out.println("Average Price: " + averagePrice);

    }
}
