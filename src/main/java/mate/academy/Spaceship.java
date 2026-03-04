package mate.academy;

public abstract class Spaceship implements Displayable, FirepowerProvider {
    private String faction;

    public Spaceship(String faction) {
        this.faction = faction;
    }

    public String getFaction() {
        return faction;
    }
}
