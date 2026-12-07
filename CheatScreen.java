package nl.cheatmenu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CheatScreen extends Screen {
    public CheatScreen() { super(Text.literal("Cheat Menu")); }

    private static Text label(Module m) {
        return Text.literal(m.label + ": " + (m.isEnabled() ? "§aAAN" : "§cUIT"));
    }

    @Override
    protected void init() {
        int y = height / 2 - Module.values().length * 12;
        for (Module m : Module.values()) {
            addDrawableChild(ButtonWidget.builder(label(m), b -> {
                m.toggle();
                b.setMessage(label(m));
            }).dimensions(width / 2 - 80, y, 160, 20).build());
            y += 24;
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() { return false; }
}
