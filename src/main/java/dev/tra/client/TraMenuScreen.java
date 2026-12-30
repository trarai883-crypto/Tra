package dev.tra.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TraMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 230;
    private static final int PANEL_HEIGHT = 210;

    public TraMenuScreen() {
        super(Component.literal("Tra Client"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int buttonWidth = 190;
        int x = left + 20;
        int y = top + 48;

        addToggle("Compact HUD", () -> TraClient.SETTINGS.compactHud,
                value -> TraClient.SETTINGS.compactHud = value, x, y, buttonWidth);
        addToggle("FPS display", () -> TraClient.SETTINGS.showFps,
                value -> TraClient.SETTINGS.showFps = value, x, y + 27, buttonWidth);
        addToggle("Nametag display", () -> TraClient.SETTINGS.showNametags,
                value -> TraClient.SETTINGS.showNametags = value, x, y + 54, buttonWidth);
        addToggle("Low particles", () -> TraClient.SETTINGS.lowParticles,
                value -> TraClient.SETTINGS.lowParticles = value, x, y + 81, buttonWidth);
        addToggle("PvP info HUD", () -> TraClient.SETTINGS.pvpInfo,
                value -> TraClient.SETTINGS.pvpInfo = value, x, y + 108, buttonWidth);

        addRenderableWidget(Button.builder(Component.literal("Close  (M / Esc)"),
                button -> onClose()).bounds(x, y + 145, buttonWidth, 20).build());
    }

    private void addToggle(String name, java.util.function.BooleanSupplier getter,
                           java.util.function.Consumer<Boolean> setter,
                           int x, int y, int width) {
        addRenderableWidget(Button.builder(toggleLabel(name, getter.getAsBoolean()), button -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            button.setMessage(toggleLabel(name, next));
        }).bounds(x, y, width, 20).build());
    }

    private Component toggleLabel(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xEE15151D);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFFFF3344);
        graphics.drawCenteredString(font, "TRA CLIENT  |  SETTINGS", width / 2, top + 15, 0xFFFFFFFF);
        graphics.drawCenteredString(font, "Fabric 1.21.11 • M opens menu", width / 2, top + 31, 0xFFAAAAAA);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
