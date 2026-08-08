package ExceptionDemo;

public class ExceptionDemo3 {
    public static void main(String[] args) {
        // throws

        // throw
        int[] arr = {};
        int max = 0;
        
        try {
            max = getMax(arr);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception");
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }
        System.out.println(max);
    }
    // throw , throws
    public static int getMax(int[] arr) throws NullPointerException, ArrayIndexOutOfBoundsException{
        if(arr == null){
            throw new NullPointerException();
        }
        if(arr.length == 0){
            throw new ArrayIndexOutOfBoundsException();
        }
        System.out.println("test aften throw new Exception");
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
