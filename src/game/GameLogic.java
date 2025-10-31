package game;

import hero.*;
import observer.*;
import strategy.*;
import decorator.*;
import java.util.Scanner;

public class GameLogic {

    // ✅ Safe integer input with range checking
    private int getValidInt(Scanner sc, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                sc.nextLine(); // clear newline
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("⚠️ Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("⚠️ Invalid input. Please enter a number.");
                sc.nextLine(); // discard invalid input
            }
        }
    }

    public void startGame() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Choose your hero type (1 - Warrior, 2 - Mage, 3 - Archer): ");
        int typeChoice = getValidInt(sc, "", 1, 3);

        String type;
        switch (typeChoice) {
            case 1 -> type = "Warrior";
            case 2 -> type = "Mage";
            case 3 -> type = "Archer";
            default -> {
                System.out.println("Invalid choice. Defaulting to Warrior.");
                type = "Warrior";
            }
        }

        System.out.print("Enter your hero name: ");
        String name = sc.nextLine();

        Hero player = HeroFactory.createHero(type, name);
        player.registerObserver(new Announcer());

        System.out.print("Enter your melee attack name: ");
        String meleeName = sc.nextLine();
        int meleeDmg = getValidInt(sc, "Enter melee attack damage (10–25): ", 10, 25);

        System.out.print("Enter your ranged attack name: ");
        String rangedName = sc.nextLine();
        int rangedDmg = getValidInt(sc, "Enter ranged attack damage (10–25): ", 10, 25);

        player.setMeleeAttack(new MeleeAttack(meleeName, meleeDmg));
        player.setRangedAttack(new RangedAttack(rangedName, rangedDmg));

        System.out.println("\nYou have chosen: " + type + " " + name + " (100 XP)");
        System.out.print("Do you want to start the battle? (yes/no): ");
        String start = sc.nextLine();
        if (!start.equalsIgnoreCase("yes")) {
            System.out.println("Maybe next time!");
            return;
        }

        Loki loki = new Loki();
        loki.registerObserver(new Announcer());

        System.out.println("\n⚔️ The battle begins! Your opponent is " + loki.getName() + " (" + loki.getHealth() + " XP)");

        int round = 1;

        while (player.isAlive() && loki.isAlive()) {
            System.out.println("\n--- Round " + round + " ---");
            System.out.println("Your turn, " + player.getName() + "!");
            System.out.println("1. " + player.meleeAttack.getName());
            System.out.println("2. " + player.rangedAttack.getName());
            int choice = getValidInt(sc, "Choose your attack: ", 1, 2);

            if (choice == 1)
                player.attack(loki, player.meleeAttack);
            else
                player.attack(loki, player.rangedAttack);

            if (!loki.isAlive()) break;

            System.out.println("\nLoki strikes back!");
            loki.randomAttack(player);

            // 🧩 Immediately stop if player dies
            if (!player.isAlive()) break;

            // ✅ Buff suggestion logic
            if (player.getHealth() + 49 < loki.getHealth()) {
                System.out.println("\nOh no you are losing! Take a buff:");
                System.out.println("1. ⚡ Attack Boost");
                System.out.println("2. 🛡️ Defense Buff");
                int buffChoice = getValidInt(sc, "Enter your choice: ", 1, 2);

                AttackStrategy oldMelee = player.meleeAttack;
                AttackStrategy oldRanged = player.rangedAttack;

                if (buffChoice == 1) {
                    player = new AttackBoostBuff(player);
                    System.out.println("✨ Attack Boost applied! Your damage is now increased by 30%!");
                } else {
                    player = new DefenseBuff(player);
                    System.out.println("✨ Defense Buff applied! You will now take 50% less damage!");
                }

                player.setMeleeAttack(oldMelee);
                player.setRangedAttack(oldRanged);
            }

            round++;
        }


        if (player.isAlive())
            System.out.println("\n🏆 " + player.getName() + " defeated Loki!");
        else
            System.out.println("\n💀 Loki defeated " + player.getName() + "!");
    }
}
