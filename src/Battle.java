public class Battle {
    private static final java.util.Random rand = new java.util.Random();

    public static void startBattle(Player player, Monster monster) {
        System.out.println("\n⚠️ ВНИМАНИЕ! НА ВАС НАПАЛ " + monster.getName().toUpperCase() + "!");

        while (player.isAlive() && monster.isAlive()) {
            if (player.isAlive()) {
                System.out.println("\nВаш ход:");
                int damage = player.attack();
                if (damage == 0) {
                    System.out.println("Вы промахнулись!");
                } else {
                    monster.takeDamage(damage);
                    System.out.println("Вы нанесли " + damage + " урона!");
                }
            }

            if (monster.isAlive()) {
                System.out.println(monster.getName() + " атакует:");
                int damage = monster.attack();
                if (damage == 0) {
                    System.out.println(monster.getName() + " промахнулся!");
                } else {
                    player.takeDamage(damage);
                    System.out.println(monster.getName() + " нанёс вам " + damage + " урона!");
                }
            }

            System.out.println("[Вы] " + player.getHealth() + " ❤️  | [Монстр] " + monster.getHealth() + " ❤️");
        }

        if (player.isAlive()) {
            System.out.println("✅ Вы победили " + monster.getName() + "!");
            player.addGold(monster.getRewardGold());
            player.addExperience(monster.getRewardExp());
            System.out.println("Вы получили " + monster.getRewardGold() + " золота и " + monster.getRewardExp() + " опыта.");
            player.checkLevelUp();
        } else {
            System.out.println("💀 Вы погибли... Игра окончена.");
            System.exit(0);
        }
    }
}