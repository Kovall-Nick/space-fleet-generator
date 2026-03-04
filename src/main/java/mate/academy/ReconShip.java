package mate.academy;

public class ReconShip extends Spaceship {
    private int maxSpeed;

    public ReconShip(String fraction, int maxSpeed) {
        super(fraction);
        if (maxSpeed >= 0 && maxSpeed <= 100) {
            this.maxSpeed = maxSpeed;
        } else {
            this.maxSpeed = 10;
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
