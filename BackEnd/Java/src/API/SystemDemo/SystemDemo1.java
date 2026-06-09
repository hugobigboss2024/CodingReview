package API.SystemDemo;

public class SystemDemo1 {
    public static void main(String[] args) {
        System.out.println(System.currentTimeMillis());

        int[] arr = {1,2,3};
        System.out.println(arr);
        int[] arr2 = new int[10];
        System.arraycopy(arr, 0, arr2, 0, 3);
        for(int i = 0; i < arr2.length; i++){
            System.out.println(arr2.length + ", " + arr2[i]);
        }
        // {0,0,0,0,1,2,3,0,0,0}
        int[] arr3 = {1,2,3,4,5,6,7,8,9,10};
        int[] arr4 = new int[10];
        System.arraycopy(arr3, 0, arr4, 4, 3);
        for(int i = 0; i < arr4.length; i++){
            System.out.println("arr4: " + arr4.length + ", " + arr4[i]);
        }
        // {0,0,7,8,9,0,0,0,0,0}
        int[] arr5 = new int[10];
        System.arraycopy(arr3, 6, arr5, 2, 3);
        for (int i = 0; i < arr5.length; i++) {
            System.out.println("arr5:" + arr5.length + ", " + arr5[i]);
        }

        System.exit(0);
    }

}
