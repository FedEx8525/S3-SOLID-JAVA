public abstract class Character {
    private final DefenseStrategy defenseStrategy;

    public Character(DefenseStrategy defenseStrategy) {
        this.defenseStrategy = defenseStrategy;
    }

    public void attack() {
    }

    public void takeDamage(int points) {
        defenseStrategy.handleDamage(points);
    }
}
