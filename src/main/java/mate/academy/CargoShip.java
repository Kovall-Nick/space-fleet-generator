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
    public void printSpecs() {
        System.out.println("Тип космічного корабля: " + getFaction() + " несе максимальну вагу "
                + getTonnage() + "тон. Його підйомна сила: " + calculateFirepower());

    }

    @Override
    public int calculateFirepower() {
        if (tonnage >= 50 && tonnage <= 100) {
            return 3;
        } else if (tonnage >= 25 && tonnage <= 49) {
            return 2;
        } else if (tonnage >= 0 && tonnage <= 24) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getTonnage() {
        return tonnage;
    }
}
