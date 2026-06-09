package exam.TwoPhonesObjectOfList;
import java.util.ArrayList;
public class test {
    public static void main(String[] args) {
        
        ArrayList<Phone> List = new ArrayList<>();

        Phone p1 = new Phone("Apple", 1000);
        Phone p2 = new Phone("Samsung", 800);
        Phone p3 = new Phone("Google", 9000);

        List.add(p1);
        List.add(p2);
        List.add(p3);

        ArrayList<Phone> resultList = getPhoneInfo(List);

        for(int i = 0 ; i < resultList.size(); i++){
            Phone p = resultList.get(i);
            System.out.println("Brand: " + p.getBrand() + ", Price: " + p.getPrice());
        }


    }
    public static ArrayList<Phone> getPhoneInfo(ArrayList<Phone> list){
        ArrayList<Phone> resultList = new ArrayList<>();
        for(int i = 0 ; i < list.size(); i++){
            Phone p = list.get(i);
            int price = p.getPrice();
            if(price < 3000){
                resultList.add(p);
            }
        }
        return resultList;
    }
}
