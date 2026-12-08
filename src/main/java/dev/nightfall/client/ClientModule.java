package dev.nightfall.client;

public final class ClientModule {
    private final String name;
    private final ModuleCategory category;
    private final String description;
    private boolean enabled;

    public ClientModule(String name, ModuleCategory category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
    }

    public String getName() { return name; }
    public ModuleCategory getCategory() { return category; }
    public String getDescription() { return description; }
    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
}
