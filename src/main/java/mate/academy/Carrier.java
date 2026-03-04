package mate.academy;

public class Carrier extends Spaceship {
    private int maxWeight;

    public Carrier(String fraction, int maxWeight) {
        super(fraction);
        if (maxWeight >= 0 && maxWeight <= 100) {
            this.maxWeight = maxWeight;
        } else {
            this.maxWeight = 10;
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
