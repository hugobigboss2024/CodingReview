package exam;

public class IntToArray {
    public static void main(String[] args) {
        
        int num = 12345;
        int temp = num;
        int count = 0;
        while (num != 0) {
            num /= 10;
            count++;
        }

        int[] arr = new int[count];
        int index = arr.length - 1;

        while (temp != 0) {
            int digit = temp % 10;
            temp /= 10;
            arr[index] = digit;
            index--;
            
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
