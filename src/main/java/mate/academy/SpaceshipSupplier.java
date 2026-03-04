package mate.academy;

import java.util.Random;

public class SpaceshipSupplier {
    private static final int SHIP_COUNT = 5;
    private static final int MAX_PERFORMANCE = 100;
    private static final int DEFAULT_COUNT = 90;

    private Random random = new Random();
    private FactionSupplier factionSupplier = new FactionSupplier();

    public Spaceship getRandomSpaceship() {
        int randomSpaceship = random.nextInt(SHIP_COUNT);
        int parametersRandom = random.nextInt(MAX_PERFORMANCE);
        String randomFactionShip = factionSupplier.getRandomFaction();
        switch (randomSpaceship) {
            case 0:
                return new Fighter(randomFactionShip, parametersRandom);
            case 1:
                return new CargoShip(randomFactionShip, parametersRandom);
            case 2:
                return new Carrier(randomFactionShip, parametersRandom);
            case 3:
                return new Cruiser(randomFactionShip, parametersRandom);
            default:
                return new ReconShip(randomFactionShip, parametersRandom);
        }
    }

    public Spaceship getDefaultSpaceship() {
        return new Cruiser(Faction.ALLIANCE.name(), DEFAULT_COUNT);
    }
}
