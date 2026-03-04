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
    public void printSpecs() {
        System.out.println("Тип космічного корабля: " + getFaction() + " на борту має "
                + getMissileCount() + " ракет. Його бойова міць: " + calculateFirepower());
    }

    @Override
    public int calculateFirepower() {
        if (missileCount >= 50 && missileCount <= 100) {
            return 3;
        } else if (missileCount >= 25 && missileCount <= 49) {
            return 2;
        } else if (missileCount >= 0 && missileCount <= 24) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getMissileCount() {
        return missileCount;
    }
}
