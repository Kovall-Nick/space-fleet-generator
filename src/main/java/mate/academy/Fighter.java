package mate.academy;

public class Fighter extends Spaceship {
    private int missileCount;

    public Fighter(String fraction, int missileCount) {
        super(fraction);
        if (missileCount >= 0 && missileCount <= 100) {
            this.missileCount = missileCount;
        } else {
            this.missileCount = 10;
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
