package InnerClass.AnonymousInnerClass;

public class test {
    public static void main(String[] args) {
        
        // 實現 -> 方法重寫 -> 創建對象
        new Swim() {
            @Override
            public void swim(){
                System.out.println("override swim method");
            }
        };
        // 繼承 -> 方法重寫 -> 創建對象
        new Animal() {
            @Override
            public void eat(){
                System.out.println("override eat method");
            }
        };

        method(
            new Animal() {
                @Override
                public void eat(){
                    System.out.println("eat");
                }
            }
        );

        Swim s = new Swim() {
            @Override
            public void swim(){
                System.out.println("匿名內部類接口多態");
            }
        };

        new Swim() {
            @Override
            public void swim(){
                System.out.println("匿名內部類接口多態");
            }
        }.swim();
    }

    public static void method(Animal a){
        a.eat();
    }
}
