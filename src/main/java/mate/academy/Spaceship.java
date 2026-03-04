package mate.academy;

public abstract class Spaceship implements Displayable, FirepowerProvider {
    private String fraction;

    public Spaceship(String fraction) {
        this.fraction = fraction;
    }

    public String getFraction() {
        return fraction;
    }
}
