package mate.academy;

import java.util.Random;

public class FactionSupplier {
    private Random random = new Random();
    public String getRandomFaction() {
        Faction[] factions = Faction.values();
        int index = random.nextInt(factions.length);
        return factions[index].name();
    }
}
