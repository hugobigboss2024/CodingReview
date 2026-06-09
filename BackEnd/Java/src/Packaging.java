public class Packaging {
    // private 成员变量,只能在类的内部访问
    // 因為封装的原则是隐藏数据,提供公共的方法来访问和修改数据
    private String type;
    // set 付值方法
    public void setType(String type) {
        // this.type = type;
        if(type.equals("Box") || type.equals("Bag") || type.equals("Envelope")) {
            this.type = type;
        } else {
            System.out.println("Invalid packaging type. Please choose Box, Bag, or Envelope.");
        }
    }
    // get 取值方法
    public String getType() {
        return type;
    }
}
