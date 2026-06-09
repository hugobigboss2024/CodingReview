package exam.TwoObjectArrays;

public class GFs {
    public static void main(String[] args) {
        GF[] gfs = new GF[4];

        GF gf1 = new GF("Alice", 25, "Female", "Reading");
        GF gf2 = new GF("Bella", 30, "Female", "Cooking");
        GF gf3 = new GF("Cathy", 28, "Female", "Traveling");
        GF gf4 = new GF("Diana", 22, "Female", "Dancing");

        gfs[0] = gf1;
        gfs[1] = gf2;
        gfs[2] = gf3;
        gfs[3] = gf4;

        int totalAge = 0;
        for(int i = 0; i < gfs.length; i++) {
            totalAge += gfs[i].getAge();
        }

        int averageAge = totalAge / gfs.length;

        int count = 0;

        for(int i = 0; i < gfs.length; i++) {
            GF gf = gfs[i];
            if(gf.getAge() > averageAge) {
                count++;
                System.out.println(gf.getName() + "," + gf.getAge() + "," + gf.getGender() + "," + gf.getHobby() );

            }
        }

        System.out.println("count: " + count);
    }
}
