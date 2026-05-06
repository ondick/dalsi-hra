import java.util.*;

public class Game {

    Scanner sc = new Scanner(System.in);

    public void start() {
        Character eptein = new Character("eptein",50);
        Character diddy = new Character("diddy",50);
        AttackAbility a = new AttackAbility("a",5);
        HealAbility h = new HealAbility("h",5);
        // ✅ ZÁKLAD 15: vytvoř 2 postavy

        // ✅ ZÁKLAD 16: přidej schopnosti (Attack, Heal)

        // 🔹 ROZŠÍŘENÍ 7: přidej DefenseAbility

        int choice;

        do {
            System.out.println("1 - použij schopnost");
            System.out.println("2 - konec");

            // 🔹 ROZŠÍŘENÍ 8: System.out.println("3 - vypiš schopnosti");

            // ⭐ BONUS 7: System.out.println("4 - použij item");

            // ✅ ZÁKLAD 17: načti volbu

            if (choice == 1) {
                // ✅ ZÁKLAD 18: vyber schopnost a použij ji
            }

            if (choice == 3) {
                // 🔹 ROZŠÍŘENÍ 9: vypiš schopnosti
            }

            if (choice == 4) {
                // ⭐ BONUS 8: práce s itemem
            }

        } while (/* ✅ ZÁKLAD 19 */);
    }
}