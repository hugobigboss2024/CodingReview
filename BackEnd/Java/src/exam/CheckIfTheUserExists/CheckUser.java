package exam.CheckIfTheUserExists;

import java.util.ArrayList;

public class CheckUser {
    public static void main(String[] args) {
        ArrayList<Users> list = new ArrayList<>();

        Users u1 = new Users("0", "root", "root");
        Users u2 = new Users("1", "admin", "123456");
        Users u3 = new Users("2", "user", "qweasdzxc");

        list.add(u1);
        list.add(u2);
        list.add(u3);

        boolean f1 = check(list, "1");
        boolean f2 = check(list, "4");

        System.out.println(f1 + "/" + f2);

        int i1 = getIndex(list, "1");
        int i2 = getIndex(list, "4");

        System.out.println(i1 + " / " + i2);

    }
    public static boolean check(ArrayList<Users> list, String id){
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).getId().equals(id)){
                return true;
            }
        }
        return false;
        // return getIndex(list, id);
    }

    public static int getIndex(ArrayList<Users> list, String id){
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).getId().equals(id)){
                return i;
            }
        }
        return -1;
    }
}
