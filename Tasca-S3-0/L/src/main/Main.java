public class Main {
    public static void main(String[] args) {
        Character warrior = new Warrior();
        Character ghost = new Ghost();

        ghost.attack();
        warrior.takeDamage(10);
        warrior.attack();
        ghost.takeDamage(10);

    }
}
