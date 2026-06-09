public class ArrayDemo1 {
    public static void main(String[] args) {
        // Array定義格式,資料類型[] 陣列名稱 ; 資料類型 陣列名稱[] ;
        // 資料類型[] 陣列名稱 = new 資料類型[陣列大小];
        // 完整格式: 
        int[] arr = new int[]{1, 2, 3, 4, 5};
        // 簡化格式:
        int[] arr2 = {1, 2, 3, 4, 5};

        // Array地址值
        System.out.println(arr); // [I@279f2327
        // Array元素值
        System.out.println(arr[0]); // 1

        // Array元素值修改
        arr[0] = 10;
        System.out.println(arr[0]); // 10

        // 輸出Array所有陣列元素
        System.out.println("陣列元素:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.println("arr2[" + i + "] = " + arr2[i]);
        }
        

    }
}
