package exam;

public class TwoDimensionalArray {
    public static void main(String[] args) {
        // 商城每個季度的銷售額
        // 第一季度：220000,660000,440000
        // 第二季度：770000,330000,880000
        // 第三季度：250000,450000,650000
        // 第四季度：110000,660000,990000
        // 算出每個季度的銷售額，並且算出全年總銷售額
        int[][] yearArr = {{220000, 660000, 440000},
                {770000, 330000, 880000},
                {250000, 450000, 650000},
                {110000, 660000, 990000}};
        int yearSum = 0;

        for (int i = 0; i < yearArr.length; i++) {
            int[] quarterArr = yearArr[i];
            int quarterSum = getSum(quarterArr);
            System.out.println("第" + (i + 1) + "季度的銷售額為：" + quarterSum);
            yearSum += quarterSum;
        }
        System.out.println("全年的銷售額為：" + yearSum);
    }
        
    public static int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
    }
        return sum;
    }
}
