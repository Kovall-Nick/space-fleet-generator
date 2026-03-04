import mate.academy.Spaceship;
import mate.academy.SpaceshipSupplier;

public class Main {
    private static final int SPACESHIP_COUNT = 8;
    private static final int HALF_ARRAY = 2;

    public static void main(String[] args) {
        SpaceshipSupplier supplier = new SpaceshipSupplier();
        Spaceship[] spaceships = new Spaceship[SPACESHIP_COUNT];
        int halfArray = spaceships.length / HALF_ARRAY;
        for (int i = 0; i < spaceships.length; i++) {
            if (i < halfArray) {
                spaceships[i] = supplier.getRandomSpaceship();
            } else {
                spaceships[i] = supplier.getDefaultSpaceship();
            }
        }

        for (Spaceship ship : spaceships) {
            ship.printSpecs();
        }
    }
}
