package nl.cheatmenu;

public enum Module {
    XRAY("Xray"),
    FREECAM("Freecam"),
    FULLBRIGHT("Fullbright"),
    FLY("Fly"),
    SPEED("Speed"),
    SPRINT("Auto Sprint");

    public final String label;
    private boolean enabled;

    Module(String label) { this.label = label; }

    public boolean isEnabled() { return enabled; }

    public void toggle() {
        enabled = !enabled;
        CheatClient.onToggle(this);
    }
}
