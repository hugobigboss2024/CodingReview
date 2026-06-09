package exam.TextBasedFightingGame;

public class Role {

    private String name;
    private int blood;

    public Role() {
    }

    public Role(String name, int blood) {
        this.name = name;
        this.blood = blood;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getBlood() {
        return blood;
    }
    public void setBlood(int blood) {
        this.blood = blood;
    }
    public void attack(Role role) {
        // 造成随机伤害，范围为1-20
        int damage = (int) (Math.random() * 20 + 1);
        // 扣除被攻击者的血量
        role.setBlood(role.getBlood() - damage);
        // 确保血量不会为负数
        if(role.getBlood() < 0) {
            role.setBlood(0); 
        }
        // 输出攻击结果
        System.out.println(this.name + " attacks " + role.getName() + " for " + damage + " damage!");
        // 输出被攻击者的剩余血量
        System.out.println(role.getName() + " has " + role.getBlood() + " blood left.");

    }
}
