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
    public void printSpecs() {
        System.out.println("Тип космічного корабля: " + getFaction() + " допустима підйомність пасажирів "
                + getMaxWeight() + "тонн. Його рівень вмісткості: " + calculateFirepower());
    }

    @Override
    public int calculateFirepower() {
        if (maxWeight >= 50 && maxWeight <= 100) {
            return 3;
        } else if (maxWeight >= 25 && maxWeight <= 49) {
            return 2;
        } else if (maxWeight >= 0 && maxWeight <= 24) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getMaxWeight() {
        return maxWeight;
    }
}
