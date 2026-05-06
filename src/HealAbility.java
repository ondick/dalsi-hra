public class HealAbility extends Ability {
    private int healAmount;

    // ✅ ZÁKLAD 7: vytvoř konstruktor
    public HealAbility(String name, int healAmount) {
        super(name); // Předáme jméno do abstraktní třídy Ability
        this.healAmount = healAmount;
    }

    /* ✅ ZÁKLAD 8:
     implementuj use():
     - zavolej heal()
     - vypiš akci */
    @Override
    public void use(Character user, Character target) {
        // Zavoláme metodu heal na cílové postavě
        // (Předpokládám, že tvá třída Character má metodu heal(int amount))
        target.heal(healAmount);

        // Vypíšeme informaci o léčení
        System.out.println(user.getName() + " použil schopnost " + getName() +
                " a vyléčil " + target.getName() + " o " + healAmount + " životů.");
    }
}