package exam;

import java.util.Random;

public class RedEnvelopeGrab {
    public static void main(String[] args) {
        /*
        int[] redEnvelopes = {2, 588, 888, 1000, 10000};
        int[] newArr = new int[redEnvelopes.length];
        Random random = new Random();
        for (int i = 0; i < redEnvelopes.length;) {
            int randomIndex = random.nextInt(redEnvelopes.length);
            int prize = redEnvelopes[randomIndex];
            boolean flag = contains(newArr, prize);
            if(!flag) {
                newArr[i] = prize;
                i++;
            } 
        }
            for (int i = 0; i < newArr.length; i++) {
                System.out.println(newArr[i]);
            }
        */
        int[] redEnvelopes = {2, 588, 888, 1000, 10000};
        Random random = new Random();
        for (int i = 0; i < redEnvelopes.length; i++) {
            int randomIndex = random.nextInt(redEnvelopes.length);
            int temp = redEnvelopes[i];
            redEnvelopes[i] = redEnvelopes[randomIndex];
            redEnvelopes[randomIndex] = temp;
        }
        for (int i = 0; i < redEnvelopes.length; i++) {
            System.out.println(redEnvelopes[i]);
        }
    }
    /*
    public static boolean contains(int[] arr, int prize) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == prize) {
                return true;
            }
        }
        return false;
    }
    */
    
}
