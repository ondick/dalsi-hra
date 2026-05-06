import java.util.*;

public class Character {
    private String name;
    private int hp;
    ArrayList<Ability> abilities;

    public Character(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void addAbility(Ability a) {
        abilities.add(a);
    }

    /* ✅ ZÁKLAD 12:
     metoda useAbility(int index, Character target) */
    public void useAbility(int index, Character target) {
        target.useAbility(index, target);
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }
    /* ✅ ZÁKLAD 13:
     metoda takeDamage(int dmg) */
    public void takeDamage(int damage) {
        hp -= damage;
    }

    /* ✅ ZÁKLAD 14:
     metoda heal(int amount) */
    public void heal(int hp) {
        this.hp += hp;
    }

    /* 🔹 ROZŠÍŘENÍ 6:
     metoda printAbilities() */

    /* ⭐ BONUS 2:
     omez max HP (např. 100) */
}