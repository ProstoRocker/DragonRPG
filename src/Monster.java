public abstract class Monster extends Entity {
    protected int rewardGold;
    protected int rewardExp;

    public Monster(String name, int health, int strength, int agility, int rewardGold, int rewardExp) {
        super(name, health, strength, agility);
        this.rewardGold = rewardGold;
        this.rewardExp = rewardExp;
    }

    public int getRewardGold() { return rewardGold; }
    public int getRewardExp() { return rewardExp; }
}