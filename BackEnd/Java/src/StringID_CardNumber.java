public class StringID_CardNumber {
    public static void main(String[] args) {
        /*
        1-2位: 省
        3-4位: 城
        5-6位: 區
        7-14位: 出生年月日
        15-16位: 出生地
        17位: 性別息碼(random)
        18位: 個人信
        */

        String id = "321281202001011234";

        String year = id.substring(6, 10);
        String month = id.substring(10,12);
        String day = id.substring(12, 14);

        System.out.println("個人信為:");
        System.out.println("出生年月日:" + year + "年" + month + "月" + day + "日");

        char gender = id.charAt(16);
        int num = gender - 48;
        if(num % 2 == 0){
           System.out.println("性別:女");
        }else{
           System.out.println("性別:男");
        }




    }
}
