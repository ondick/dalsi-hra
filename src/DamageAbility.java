public abstract class DamageAbility extends Ability {
    private int damage;
    public DamageAbility(String name, int damage) {
        super(name);
        this.damage = damage;
    }

    // 🔹 ROZŠÍŘENÍ 1: přidej atribut damage

    // 🔹 ROZŠÍŘENÍ 2: vytvoř konstruktor (použij super)

    /* 🔹 ROZŠÍŘENÍ 3:
     vytvoř metodu dealDamage(Character target)
     hint: zkus použít target.takeDamage(...) */
    public void  takeDamage(Character target) {
        target.takeDamage(damage);
    }
}