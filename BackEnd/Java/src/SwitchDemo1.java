public class SwitchDemo1 {
    public static void main(String[] args) {
        // 輸入一個數字，判斷這個數字是1-7的哪一天，輸出對應的星期幾，如果輸入的數字不在1-7之間，則輸出"輸入錯誤"。
        int day = 3; // 假設輸入的數字是3
        switch (day) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("輸入錯誤");
        }

        
    }
}
