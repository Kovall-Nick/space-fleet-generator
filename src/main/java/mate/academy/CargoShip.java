package mate.academy;

public class CargoShip extends Spaceship {
    private int tonnage;

    public CargoShip(String fraction, int tonnage) {
        super(fraction);
        if (tonnage >= 0 && tonnage <= 100) {
            this.tonnage = tonnage;
        } else {
            this.tonnage = 10;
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
