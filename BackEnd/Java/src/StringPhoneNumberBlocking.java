public class StringPhoneNumberBlocking {
    public static void main(String[] args) {
        
        String phoneNumber = "13112349468";

        String start = phoneNumber.substring(0, 3);
        String end = phoneNumber.substring(7);

        String reault = start + "****" + end;

        System.out.println(reault);

    }
}
