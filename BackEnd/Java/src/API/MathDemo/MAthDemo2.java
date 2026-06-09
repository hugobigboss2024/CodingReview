package API.MathDemo;

public class MAthDemo2 {
    public static void main(String[] args) {
        
        System.out.println(isPrime(997));
        
        int count = 0;
        for(int i = 100; i <= 999; i++){
            int ge = i %100;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            double sum = Math.pow(ge, 3) + Math.pow(shi, 3) + Math.pow(bai, 3);
            if(sum == i){
                count++;
            }
        }
        System.out.println("count:" + count);

    }

    public static boolean isPrime(int num){
        int count = 0;
        for(int i = 2; i < Math.sqrt(num); i++){
            count++;
            if(num % i == 0){
                return false;
            }
        }
        System.out.println("isPrime:" + count);
        return true;
    }
}
