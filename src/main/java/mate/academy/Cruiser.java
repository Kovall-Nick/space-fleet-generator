package mate.academy;

public class Cruiser extends Spaceship {
    private int shieldCapacity;

    public Cruiser(String fraction, int shieldCapacity) {
        super(fraction);
        if (shieldCapacity >= 0 && shieldCapacity <= 100) {
            this.shieldCapacity = shieldCapacity;
        } else {
            this.shieldCapacity = 10;
            System.out.println("Перевищено допустимий ліміт");
        }
    }

    @Override
    public void prinSpecs() {

    }

    @Override
    public int calculateFirepower() {
        return 0;
    }
}
