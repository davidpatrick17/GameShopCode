package ncl.david.gamesshop.model;

/**
 * Known platforms for games. Use {@link #fromString(String)} to parse user supplied values.
 */
public enum Platform {
    NES("NES"),
    SNES("SNES"),
    MEGA_DRIVE("Mega Drive"),
    N64("N64"),
    PS1("PlayStation"),
    PS2("PlayStation 2"),
    XBOX("Xbox"),
    SWITCH("Nintendo Switch"),
    PC("PC"),
    OTHER("Other");

    private final String displayName;

    Platform(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns a human\-readable name for the platform.
     */
    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Parse a string into a Platform. Returns {@code OTHER} when no known platform matches.
     *
     * Examples accepted: "nes", "NES", "mega drive", "Mega-Drive", "PlayStation 2", etc.
     */
    public static Platform fromString(String s) {
        if (s == null) return OTHER;
        String norm = s.trim().replace('-', ' ').replace('_', ' ').toLowerCase();
        switch (norm) {
            case "nes": return NES;
            case "snes": return SNES;
            case "megadrive":
            case "mega drive":
            case "mega": return MEGA_DRIVE;
            case "n64": return N64;
            case "ps1":
            case "playstation": return PS1;
            case "ps2":
            case "playstation 2":
            case "playstation2": return PS2;
            case "xbox": return XBOX;
            case "switch":
            case "nintendo switch": return SWITCH;
            case "pc":
            case "personal computer": return PC;
            default: return OTHER;
        }
    }
}