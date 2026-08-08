package Algorithm;

public class BlockSearch {
    public static void main(String[] args) {
        // 分块查找
        // 創建blockArr存放每一個块對象的信息
        // 查找blockArr確定要查找的數據屬於那一块
        // 在loop那一块的數據
  // 32 -34
        int[] arr = {16,5,9,12,21,18,32,23,37,26,45,34,50,48,61,52,73,66};
        Block b1 = new Block(21,0,5);
        Block b2 = new Block(45, 6, 11);
        Block b3 = new Block(73, 12, 17);

        Block[] blockArr = {b1,b2,b3};

        int num = 34;

        int index = getIndex(blockArr, arr, num);
        System.out.println(index);

    }
    // 利用分块查找的原理找num的索引
    private static int getIndex(Block[] blockArr, int[] arr, int num){
        int indexBlock = findIndexBlock(blockArr, num);
        if(indexBlock == -1){
            return -1;
        }
        // int max = blockArr[indexBlock].getMax();
        int startIndex = blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();
        
        for (int i = startIndex; i <= endIndex; i++) {
            if(arr[i] == num){
                return i;
            }
        }
        return -1;
    }
    // 查找方便在那一块
    public static int findIndexBlock(Block[] blockArr, int num){
        for (int i = 0; i < blockArr.length; i++) {
            if(num <= blockArr[i].getMax()){
                return i;
            }
        }
        return -1;
    }
}
class Block {
    // for Block Serch
    private int max;  // 块中最大值
    private int startIndex;  // 起始索引
    private int endIndex;  // 結束索引
    public Block() {
    }
    public Block(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }
    public int getMax() {
        return max;
    }
    public void setMax(int max) {
        this.max = max;
    }
    public int getStartIndex() {
        return startIndex;
    }
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }
    public int getEndIndex() {
        return endIndex;
    }
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }
    
}
