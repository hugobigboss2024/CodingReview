public class SwitchDemo2 {
    public static void main(String[] args) {
        int a = 1;
        switch (a) {
            case 1 -> {
                System.out.println("a is 1");
            }
            case 2 -> {
                System.out.println("a is 2");
            }
            default -> {
                System.out.println("a is not 1 or 2");
            }
        }
        int b = 2;
        switch (b) {
            case 1 -> System.out.println("b is 1");
            case 2 -> System.out.println("b is 2");
            default -> System.out.println("b is not 1 or 2");
        }
    }
}
