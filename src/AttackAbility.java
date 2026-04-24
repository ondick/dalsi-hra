public class AttackAbility extends DamageAbility {
    public AttackAbility(String name) {
        super(name);
    }

    @Override
    public void use(Character user, Character target) {
        System.out.println("dealing dagage"); //vrat se k tomu
    }

    // ✅ ZÁKLAD 5:vytvoř konstruktor

    /* ✅ ZÁKLAD 6:
     implementuj use():
     - zavolej dealDamage()
     - vypiš akci */
}