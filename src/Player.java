public class Player extends Entity {
    private int level;
    private int potionCount;

    public Player(String name) {
        super(name, 100, 15, 20);
        this.level = 1;
        this.potionCount = 0;
    }

    public void healWithPotion() {
        if (potionCount > 0) {
            int healAmount = 30;
            health += healAmount;
            if (health > 100) health = 100;
            potionCount--;
            System.out.println("Вы выпили зелье и восстановили 30 здоровья.");
        } else {
            System.out.println("У вас нет зелий!");
        }
    }

    public void buyPotion() {
        if (gold >= 20) {
            gold -= 20;
            potionCount++;
            System.out.println("Вы купили зелье лечения за 20 золота.");
        } else {
            System.out.println("Недостаточно золота!");
        }
    }

    public void checkLevelUp() {
        int neededExp = level * 10;
        if (experience >= neededExp) {
            level++;
            strength += 5;
            health += 20;
            agility += 3;
            System.out.println("🎉 Поздравляем! Вы достигли уровня " + level + "!");
        }
    }

    public int getPotionCount() { return potionCount; }
    public int getLevel() { return level; }
}