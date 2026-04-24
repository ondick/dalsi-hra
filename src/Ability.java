public abstract class Ability {
    private String name;

    public Ability(String name) {
        this.name = name;
    }
    public abstract void use(Character user, Character target);

    public String getName() {
        return name;
    }


}