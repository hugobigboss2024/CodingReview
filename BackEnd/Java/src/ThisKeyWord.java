public class ThisKeyWord {
    // this關鍵字用於引用當前對象的成員變量或方法
    private String name;

    public void setName(String name) {
        this.name = name; // 使用this關鍵字來區分成員變量和參數
    }

    public String getName() {
        return this.name; // 使用this關鍵字來引用當前對象的成員變量
    }
}
