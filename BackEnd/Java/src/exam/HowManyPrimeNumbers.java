package exam;

public class HowManyPrimeNumbers {
    public static void main(String[] args) {
        System.out.println(countPrimes(101, 200)); 
    }
    public static int countPrimes(int m,int n) {
        int count = 0;
        for (int i = m; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                count++;
            }
        }
        return count;
    }
}
