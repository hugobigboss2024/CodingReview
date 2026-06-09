public class IfDemo2 {
    public static void main(String[] args) {
        
        boolean flag = true;
        // 常用
        if (flag == false) {
            System.out.println("flag is true");
            
        }
        // 簡化 //但()只能放boolean類型的表達式
        if (flag) {
            System.out.println("flag is true");
        }
    }
}
