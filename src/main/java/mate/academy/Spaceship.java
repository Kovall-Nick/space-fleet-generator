package mate.academy;

public abstract class Spaceship implements Displayable, FirepowerProvider {
    private String faction;

    public Spaceship(String fraction) {
        this.faction = fraction;
    }

    public String getFaction() {
        return faction;
    }
}
