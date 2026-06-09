package exam.TextBasedFightingGame;

public class GameTest {
    public static void main(String[] args) {
        
        Role Iron = new Role("Iron", 100);
        Role CaptainAmerica = new Role("CaptainAmerica", 100);

        
        while(Iron.getBlood() > 0 && CaptainAmerica.getBlood() > 0) {
            Iron.attack(CaptainAmerica);
            if(CaptainAmerica.getBlood() <= 0) {
                System.out.println(CaptainAmerica.getName() + " has been defeated!");
                break;
            }
            CaptainAmerica.attack(Iron);
            if(Iron.getBlood() <= 0) {
                System.out.println(Iron.getName() + " has been defeated!");
                break;
            }
        }
    }
}
