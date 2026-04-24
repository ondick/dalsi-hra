import java.util.*;

public class Character {
    private String name;
    private int hp;
    ArrayList<Ability> abilities;
    /* ✅ ZÁKLAD 9:
     name
     hp
     ArrayList<Ability> abilities */

    /* ✅ ZÁKLAD 10:
     konstruktor */

    public Character(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }
    /* ✅ ZÁKLAD 11:
     metoda addAbility(Ability a) */
    public void addAbility(Ability a) {
        abilities.add(a);
    }

    /* ✅ ZÁKLAD 12:
     metoda useAbility(int index, Character target) */
    public void useAbility(int index, Character target) {

    }

    /* ✅ ZÁKLAD 13:
     metoda takeDamage(int dmg) */

    /* ✅ ZÁKLAD 14:
     metoda heal(int amount) */

    /* 🔹 ROZŠÍŘENÍ 6:
     metoda printAbilities() */

    /* ⭐ BONUS 2:
     omez max HP (např. 100) */
}