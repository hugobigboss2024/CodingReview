import java.util.Scanner;

public class StringAmountConversion {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int money;
        while (true) {
        System.out.println("輸入金額");
        money = sc.nextInt();
        if(money >= 0 && money <= 999999999){
           break;
        }else{
           System.out.println("金額無效");
        }
        }

        // 把money轉中文
        String moneyStr = "";
        while (true) {
            int ge = money % 10;
            money = money / 10;
            String capitaNumber = getCapitalNumber(ge);
            moneyStr = capitaNumber + moneyStr;
            if(money == 0){
                break;
            }
        }

        // 如不夠7位數加上零
        int count = 7 - moneyStr.length();
        for(int i = 0; i < count; i++){
            moneyStr = "零" + moneyStr;
        }

        // 加入單位
        String result = "";
        String[] arr = {"佰","拾","萬","仟","佰","拾","元"};
        for(int i = 0; i < moneyStr.length(); i++){
            char c = moneyStr.charAt(i);
            result = result + c + arr[i];
        }

        System.out.println(result);


        
    }
    // 查表法?
    public static String getCapitalNumber(int number){
        String[] arr = {"零","壹","貳","參","肆","伍","陸","柒","捌","玖"};
        return arr[number];
    }
}
