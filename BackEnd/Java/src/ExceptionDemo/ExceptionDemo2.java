package ExceptionDemo;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        // Exception
        // try catch
        int[] arr = {1,2,3,4,5};
        /*
        try {
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception: arr len < 10");
        }
        */

        // Exception中的常見方法
        // Throwable的成員方法
        try {
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // String getMessage() 返回此throwable的長細消息字符串
            System.out.println("String getMessage() 返回此throwable的長細消息字符串");
            String message = e.getMessage();
            System.out.println(message);
            // String toString() 返回此可拋出的簡短描述
            System.out.println("String toString() 返回此可拋出的簡短描述");
            String str = e.toString();
            System.out.println(str);
            // void printStackTrace() 把異常的錯誤信息輸出在控制台
            System.out.println("void printStackTrace() 把異常的錯誤信息輸出在控制台");
            e.printStackTrace();
        }
        System.out.println("run test");

    }
}
