package dev.averneth.client;

import net.minecraft.text.Text;

final class YarnGuiTitle {
    private YarnGuiTitle() {
    }

    static Text title() {
        return Text.literal("Averneth");
    }
}
