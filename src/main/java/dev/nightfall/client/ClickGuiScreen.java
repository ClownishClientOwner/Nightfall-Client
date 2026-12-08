package dev.nightfall.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL = 0xE6191724;
    private static final int ACCENT = 0xFF9B5CFF;
    private static final int TEXT = 0xFFF2EEFF;
    private static final int MUTED = 0xFFB9ADC9;

    public ClickGuiScreen() {
        super(Text.literal("NIGHTFALL CLIENT"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = Math.max(12, (width - 360) / 2);
        int top = Math.max(12, (height - 250) / 2);
        int right = Math.min(width - 12, left + 360);
        int bottom = Math.min(height - 12, top + 250);

        context.fill(left, top, right, bottom, PANEL);
        context.fill(left, top, right, top + 3, ACCENT);
        context.drawTextWithShadow(textRenderer, "N I G H T F A L L", left + 14, top + 13, TEXT);
        context.drawTextWithShadow(textRenderer, "CLIENT  /  1.21.11", left + 14, top + 29, MUTED);

        int y = top + 53;
        int column = 0;
        int columnWidth = 164;
        for (ModuleCategory category : ModuleCategory.values()) {
            int x = left + 14 + (column % 2) * 174;
            if (column > 0 && column % 2 == 0) y += 1;
            context.fill(x, y, x + columnWidth, y + 20, 0xFF30263F);
            context.drawTextWithShadow(textRenderer, category.name(), x + 7, y + 6, ACCENT);
            y += 24;

            for (ClientModule module : NightfallClient.MODULES.getModules(category)) {
                int color = module.isEnabled() ? 0xFF48315F : 0xFF241F2D;
                context.fill(x, y, x + columnWidth, y + 19, color);
                context.drawTextWithShadow(textRenderer, module.getName(), x + 7, y + 5, TEXT);
                context.drawTextWithShadow(textRenderer, module.isEnabled() ? "ON" : "OFF",
                        x + columnWidth - 28, y + 5, module.isEnabled() ? 0xFFBFA0FF : MUTED);
                y += 21;
            }
            if (column % 2 == 1) y = top + 53;
            column++;
        }

        context.drawTextWithShadow(textRenderer, "Right-click a module to toggle  |  ESC to close",
                left + 14, bottom - 17, MUTED);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 1) {
            int left = Math.max(12, (width - 360) / 2);
            int top = Math.max(12, (height - 250) / 2) + 53;
            int column = mouseX < left + 188 ? 0 : 1;
            int x = left + 14 + column * 174;
            int y = top;
            for (ModuleCategory category : ModuleCategory.values()) {
                int categoryColumn = ModuleCategory.values().length;
                // Determine the visible column and row using the same two-column layout.
                if ((category.ordinal() % 2) == column) {
                    int categoryY = top + (category.ordinal() / 2) * 0;
                    categoryY = y;
                    int moduleY = categoryY + 24;
                    for (ClientModule module : NightfallClient.MODULES.getModules(category)) {
                        if (mouseX >= x && mouseX <= x + 164 && mouseY >= moduleY && mouseY <= moduleY + 19) {
                            module.toggle();
                            return true;
                        }
                        moduleY += 21;
                    }
                    if (column == 0) y = top;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
