public abstract class Entity {
    protected String name;
    protected int health;
    protected int strength;
    protected int agility;
    protected int gold;
    protected int experience;

    public Entity(String name, int health, int strength, int agility) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.gold = 0;
        this.experience = 0;
    }

    public int attack() {
        java.util.Random rand = new java.util.Random();
        if (rand.nextInt(101) > 3 * agility) {
            return 0; // промах
        }

        int damage = strength;
        if (rand.nextInt(100) < 10) {
            System.out.println("💥 КРИТИЧЕСКИЙ УДАР!");
            damage *= 2;
        }
        return damage;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getGold() { return gold; }
    public int getExperience() { return experience; }

    public void addGold(int amount) {
        gold += amount;
    }

    public void addExperience(int exp) {
        experience += exp;
    }

    @Override
    public String toString() {
        return String.format("%s [Здоровье: %d, Сила: %d, Ловкость: %d, Золото: %d, Опыт: %d]",
                name, health, strength, agility, gold, experience);
    }
}