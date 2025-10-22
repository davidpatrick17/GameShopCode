package ncl.david.gamesshop.model;

import java.util.Objects;

/** Immutable value object representing a game. */
public final class Game {
    private final String name;
    private final String console;
    private final int yearOfRelease;

    /** All fields required. */
    public Game(String name, String console, int yearOfRelease) {
        this.name = Objects.requireNonNull(name);
        this.console = Objects.requireNonNull(console);
        this.yearOfRelease = yearOfRelease;
    }
/** Getters only, no setters to keep immutable. */
    public String getName() { return name; }
    public String getConsole() { return console; }
    public int getYearOfRelease() { return yearOfRelease; }

    /** Simple stable id; swap to UUID if you prefer. */
    public String getId() {
        return (name + "-" + console + "-" + yearOfRelease).toLowerCase().replace(' ', '_');
    }

    /** Equality based on all fields, case-insensitive for strings. */
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game)) return false;
        Game game = (Game) o;
        return yearOfRelease == game.yearOfRelease &&
                name.equalsIgnoreCase(game.name) &&
                console.equalsIgnoreCase(game.console);
    }

    @Override public int hashCode() {
        return Objects.hash(name.toLowerCase(), console.toLowerCase(), yearOfRelease);
    }

    @Override public String toString() {
        return name + " (" + console + ", " + yearOfRelease + ")";
    }
}
