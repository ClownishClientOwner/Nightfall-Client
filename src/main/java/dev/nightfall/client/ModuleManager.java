package dev.nightfall.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private final List<ClientModule> modules = new ArrayList<>();

    public ModuleManager() {
        // Safe starter modules: UI/HUD demos and local quality-of-life toggles only.
        add("Array List", ModuleCategory.HUD, "Shows enabled demo modules in the ClickGUI.");
        add("Coordinates", ModuleCategory.HUD, "Displays local player coordinates.");
        add("FPS Display", ModuleCategory.HUD, "Displays the current frame rate.");
        add("Time Display", ModuleCategory.HUD, "Displays the in-game time.");
        add("Fullbright Preview", ModuleCategory.RENDER, "Visual demo toggle; no server interaction.");
        add("Hitbox Preview", ModuleCategory.RENDER, "Reserved visual preview toggle.");
        add("Sprint Status", ModuleCategory.MOVEMENT, "Displays whether sprint is active.");
        add("Inventory Status", ModuleCategory.PLAYER, "Displays basic inventory status.");
        add("World Info", ModuleCategory.WORLD, "Displays local world information.");
        add("Combat HUD", ModuleCategory.COMBAT, "Display-only combat HUD placeholder.");
        add("Packet Lab", ModuleCategory.EXPLOITS, "Offline educational placeholder; sends no packets.");
        add("Notifications", ModuleCategory.MISC, "Demo notification toggle.");
    }

    private void add(String name, ModuleCategory category, String description) {
        modules.add(new ClientModule(name, category, description));
    }

    public List<ClientModule> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<ClientModule> getModules(ModuleCategory category) {
        return modules.stream().filter(module -> module.getCategory() == category).toList();
    }
}
