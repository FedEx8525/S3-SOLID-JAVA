public class Ghost extends Character {

    public Ghost() {
        super(new ImmuneDefense());
    }

    @Override
    public void attack() {
        System.out.println("The ghost casts a spooky spell.");
    }

}
