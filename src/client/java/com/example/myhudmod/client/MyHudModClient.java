package com.example.myhudmod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

public class MyHudModClient implements ClientModInitializer {

@Override
public void onInitializeClient() {
HudRenderCallback.EVENT.register(this::renderHud);
}

private void renderHud(GuiGraphics graphics, DeltaTracker tickCounter) {
Minecraft mc = Minecraft.getInstance();
if (mc.player == null || mc.options.hideGui) return;

int screenWidth = mc.getWindow().getGuiScaledWidth();
int screenHeight = mc.getWindow().getGuiScaledHeight();

renderWatermark(graphics, mc);
renderModuleList(graphics, mc, screenWidth);
renderPotions(graphics, mc, screenHeight);
renderArmor(graphics, mc, screenWidth, screenHeight);
}

private void renderWatermark(GuiGraphics graphics, Minecraft mc) {
String text = "MyClient | " + mc.getFps() + " FPS";
int width = mc.font.width(text) + 12;

// Темна плашка + фіолетова смужка зверху
graphics.fill(10, 10, 10 + width, 26, 0xAA121218);
graphics.fill(10, 10, 10 + width, 12, 0xFF8A2BE2);
graphics.drawString(mc.font, text, 16, 15, 0xFFFFFFFF);
}

private void renderModuleList(GuiGraphics graphics, Minecraft mc, int screenWidth) {
String[] modules = {"HUD", "TargetHUD", "Sprint", "FullBright"};
int y = 10;

for (String mod : modules) {
int textWidth = mc.font.width(mod);
int x = screenWidth - textWidth - 16;

graphics.fill(x - 4, y, screenWidth - 10, y + 14, 0x99121218);
graphics.fill(screenWidth - 12, y, screenWidth - 10, y + 14, 0xFF8A2BE2);
graphics.drawString(mc.font, mod, x, y + 3, 0xFFE0E0E0);
y += 15;
}
}

private void renderPotions(GuiGraphics graphics, Minecraft mc, int screenHeight) {
Collection<MobEffectInstance> effects = mc.player.getActiveEffects();
if (effects.isEmpty()) return;

int y = screenHeight / 2 - 20;
for (MobEffectInstance effect : effects) {
String name = effect.getEffect().value().getDisplayName().getString();
int seconds = effect.getDuration() / 20;
String label = name + " (" + seconds + "s)";
int width = mc.font.width(label) + 10;

graphics.fill(10, y, 10 + width, y + 14, 0x99121218);
graphics.drawString(mc.font, label, 15, y + 3, 0xFFBB86FC);
y += 16;
}
}

private void renderArmor(GuiGraphics graphics, Minecraft mc, int screenWidth, int screenHeight) {
EquipmentSlot[] slots = {EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
int x = screenWidth / 2 + 12;
int y = screenHeight - 55;

for (EquipmentSlot slot : slots) {
ItemStack armor = mc.player.getItemBySlot(slot);
if (!armor.isEmpty()) {
graphics.renderItem(armor, x, y);
graphics.renderItemDecorations(mc.font, armor, x, y);
x += 18;
}
}
}
}
