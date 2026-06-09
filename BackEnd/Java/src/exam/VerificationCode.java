package exam;

import java.util.Random;

public class VerificationCode {
    public static void main(String[] args) {
        System.out.println(getCode());

    }
    public static String getCode(){
        char[] code = new char[52];
    for(int i = 0; i < code.length; i++) {
        if(i <= 25) {
            code[i] = (char)(97 + i);
        } else {
            code[i] = (char)(65 + i - 26);
        }
    }
    String result = "";
    Random random = new Random();
    for(int i = 0; i < 4; i++) {
        int index = random.nextInt(code.length);
        result += code[index];
    }
    int num = random.nextInt(10);
    result += num;

    return result;
    }
    /*
    char[] code = new char[52];
    for(int i = 0; i < code.length; i++) {
        if(i <= 25) {
            code[i] = (char)(97 + i);
        } else {
            code[i] = (char)(65 + i - 26);
        }
    }
    string result = "";
    Random random = new Random();
    for(int i = 0; i < 4; i++) {
        int index = random.nextInt(code.length);
        result += code[index];
    }
    int num = random.nextInt(10);
    result += num;

    System.out.println(result);
    */
}
