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
    public void printSpecs() {
        System.out.println("Тип космічного корабля: " + getFaction() + " розвиває швидкість "
                + getMaxSpeed() + "км/с. Його прискорення має рівень: " + calculateFirepower());
    }

    @Override
    public int calculateFirepower() {
        if (maxSpeed >= 50 && maxSpeed <= 100) {
            return 3;
        } else if (maxSpeed >= 25 && maxSpeed <= 49) {
            return 2;
        } else if (maxSpeed >= 0 && maxSpeed <= 24) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }
}
