import java.util.Scanner;

public class Trader {
    public void trade(Player player) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- 🏪 Торговец ---");
            System.out.println("Привет, путник! Что желаешь?");
            System.out.println("1. Купить зелье лечения (20 золота)");
            System.out.println("2. Посмотреть своё золото");
            System.out.println("3. Вернуться в город");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    player.buyPotion();
                    break;
                case "2":
                    System.out.println("У вас " + player.getGold() + " золота.");
                    break;
                case "3":
                    System.out.println("Вы вернулись в город.");
                    return;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
    }
}