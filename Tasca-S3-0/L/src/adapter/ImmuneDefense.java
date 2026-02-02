public class ImmuneDefense implements DefenseStrategy{
    @Override
    public void handleDamage(int points) {
        System.out.println("A ghost cannot take physical damage!");
    }
}
