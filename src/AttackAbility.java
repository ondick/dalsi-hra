public class AttackAbility extends DamageAbility {

    // ✅ ZÁKLAD 5: Vytvoř konstruktor
    // Konstruktor předá jméno a poškození dál do rodičovské třídy (DamageAbility)
    public AttackAbility(String name, int damage) {
        super(name, damage);
    }

    /* ✅ ZÁKLAD 6:
     Implementuj use():
     - zavolej dealDamage()
     - vypiš akci */
    @Override
    public void use(Character user, Character target) {
        // Zavoláme metodu pro udělení poškození, kterou dědíme z DamageAbility
        target.takeDamage(5);

        // Vypíšeme informaci o provedené akci do konzole
        System.out.println(user.getName() + " použil " + getName() +
                " a zaútočil na " + target.getName() + "!");
    }
}