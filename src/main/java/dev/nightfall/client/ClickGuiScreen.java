package dev.nightfall.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.Click;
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

        int[] columnY = {top + 53, top + 53};
        int columnWidth = 164;
        for (ModuleCategory category : ModuleCategory.values()) {
            int column = category.ordinal() % 2;
            int x = left + 14 + column * 174;
            int y = columnY[column];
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
            columnY[column] = y + 4;
        }

        context.drawTextWithShadow(textRenderer, "Right-click a module to toggle  |  ESC to close",
                left + 14, bottom - 17, MUTED);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == 1) {
            int left = Math.max(12, (width - 360) / 2);
            int top = Math.max(12, (height - 250) / 2) + 53;
            int[] columnY = {top, top};
            for (ModuleCategory category : ModuleCategory.values()) {
                int column = category.ordinal() % 2;
                int x = left + 14 + column * 174;
                int y = columnY[column] + 24;
                for (ClientModule module : NightfallClient.MODULES.getModules(category)) {
                    if (click.x() >= x && click.x() <= x + 164
                            && click.y() >= y && click.y() <= y + 19) {
                        module.toggle();
                        return true;
                    }
                    y += 21;
                }
                columnY[column] = y + 4;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
