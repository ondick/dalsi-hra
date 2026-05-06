public class DefenseAbility extends Ability {
    public DefenseAbility(String name) {
        super(name);
    }

    @Override
    public void use(Character user, Character target) {
        System.out.println("brani se");
    }

    // 🔹 ROZŠÍŘENÍ 4: vytvoř konstruktor

    /* 🔹 ROZŠÍŘENÍ 5:
     implementuj use():
     - vypiš "brání se" */

    // ⭐ BONUS 1: přidej efekt (např. snížení damage)
}