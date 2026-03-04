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
    public void printSpecs() {
        System.out.println("Тип космічного корабля: " + getFaction() + " має рівеь броні "
                + getShieldCapacity() + "дм. Його захисну міць: " + calculateFirepower());

    }

    @Override
    public int calculateFirepower() {
        if (shieldCapacity >= 50 && shieldCapacity <= 100) {
            return 3;
        } else if (shieldCapacity >= 25 && shieldCapacity <= 49) {
            return 2;
        } else if (shieldCapacity >= 0 && shieldCapacity <= 24) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getShieldCapacity() {
        return shieldCapacity;
    }
}
