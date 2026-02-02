public class NormalDefense implements DefenseStrategy{
    @Override
    public void handleDamage(int points) {
        System.out.println("The warrior resists and only takes " + (points / 2) + " points of damage.");
    }
}
