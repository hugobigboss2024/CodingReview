public class objectGirlFriend {
    public static void main(String[] args) {
        GirlFriend gf = new GirlFriend();
        gf.name = "bb";
        gf.age = 20;
        gf.gender = "Female";
        System.out.println("Name: " + gf.name);
        System.out.println("Age: " + gf.age);
        System.out.println("Gender: " + gf.gender);
        gf.sleep();
        gf.eat();

        GirlFriend gf2 = new GirlFriend();
        gf2.name = "mary";
        gf2.age = 22;
        gf2.gender = "Female";
        System.out.println("Name: " + gf2.name);
        System.out.println("Age: " + gf2.age);
        System.out.println("Gender: " + gf2.gender);
        gf2.sleep();
        gf2.eat();
    }
}
