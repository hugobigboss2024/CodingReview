public class ArrayDemo2 {
    public static void main(String[] args) {
        // Array 儲1-10,找一共有多少可以被3整除的數字
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0) {
                count++;
            }
        }
        System.out.println("可以被3整除的數字有 " + count + " 個");
        // Array中如果是奇數,就把當前的數字乘以2,如果是偶數就把當前的數字除以2
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                arr[i] = arr[i] / 2;
            } else {
                arr[i] = arr[i] * 2;
            }
        }
        System.out.println("修改後的陣列元素:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("arr[" + i + "] = " + arr[i]);
        }
        
        // 声明一个数组,并分配内存空间
        int[] arr1 = new int[5];
        // 给数组元素赋值
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;
        // 访问数组元素
        System.out.println("数组元素为:");
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
    }
}
