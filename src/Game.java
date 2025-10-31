import java.util.Scanner;

public class Game {
    private static final Scanner scanner = new Scanner(System.in);
    private static Player player;
    private static Trader trader = new Trader();

    public static void main(String[] args) {
        System.out.println("🎮 ДОБРО ПОЖАЛОВАТЬ В МИР ПРИКЛЮЧЕНИЙ!");

        System.out.print("Введите имя вашего героя: ");
        String playerName = scanner.nextLine();
        player = new Player(playerName);

        System.out.println("Привет, " + playerName + "! Приключения начинаются...\n");

        gameLoop();
    }

    public static void gameLoop() {
        while (true) {
            System.out.println("\n--- 🌍 ГЛАВНОЕ МЕНЮ ---");
            System.out.println("Куда вы хотите пойти?");
            System.out.println("1. К торговцу");
            System.out.println("2. В тёмный лес");
            System.out.println("3. На выход");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    trader.trade(player);
                    break;
                case "2":
                    enterForest();
                    break;
                case "3":
                    System.out.println("Спасибо за игру! До встречи!");
                    System.exit(0);
                default:
                    System.out.println("Неверный выбор. Введите 1, 2 или 3.");
            }
        }
    }

    private static void enterForest() {
        Monster monster = Math.random() < 0.5 ? new Goblin() : new Skeleton();
        Battle.startBattle(player, monster);
        afterBattle();
    }

    private static void afterBattle() {
        while (true) {
            System.out.println("\nЧто дальше?");
            System.out.println("1. Вернуться в город");
            System.out.println("2. Пойти в тёмный лес снова");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return;
                case "2":
                    enterForest();
                    return;
                default:
                    System.out.println("Выберите 1 или 2.");
            }
        }
    }
}