package exam;

public class CountTheNumberOfPeopleOnTheBus {
    
    public static void main(String[] args) {
        /* 一開始沒有乘客
        第一站:  上一位乘客
        第二站:  上兩位乘客, 下一位乘客
        第三站:  上兩位乘客, 下一位乘客
        第四站:  下一位乘客
        第五站:  上一位乘客
         到終點站,車上共有多少位乘客?*/

         int count = 0;
         count = count + 1; 
         count = count + 2 - 1;
         count = count + 2 - 1;
         count = count - 1;
         count = count + 1;
         System.out.println("At the final stop, there were a total of " + count + " passengers on the train.");
    }
}
