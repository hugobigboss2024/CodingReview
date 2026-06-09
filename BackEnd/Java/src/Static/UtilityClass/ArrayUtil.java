package Static.UtilityClass;

public class ArrayUtil {
    private ArrayUtil() {
        
    }
    public static String printArr(int[] arr){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for(int i = 0; i < arr.length; i++){
            sb.append(arr[i]);
            if(i != arr.length - 1){
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static double getAverage(int[] arr){
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        return (double) sum / arr.length;
    }
}
