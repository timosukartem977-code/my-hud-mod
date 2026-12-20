package com.example.myhudmod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;

import java.util.Collection;

public class MyHudModClient implements ClientModInitializer {

@Override
public void onInitializeClient() {
HudRenderCallback.EVENT.register(this::renderHud);
}

private void renderHud(DrawContext context, DeltaTracker tickCounter) {
MinecraftClient mc = MinecraftClient.getInstance();
if (mc.player == null || mc.options.hudHidden) return;

int screenWidth = mc.getWindow().getScaledWidth();
int screenHeight = mc.getWindow().getScaledHeight();

renderWatermark(context, mc);
renderModuleList(context, mc, screenWidth);
renderPotions(context, mc, screenHeight);
renderArmor(context, mc, screenWidth, screenHeight);
}

private void renderWatermark(DrawContext context, MinecraftClient mc) {
String text = "MyClient | " + mc.getCurrentFps() + " FPS";
int width = mc.textRenderer.getWidth(text) + 12;

// Темна плашка + фіолетова смужка зверху
context.fill(10, 10, 10 + width, 26, 0xAA121218);
context.fill(10, 10, 10 + width, 12, 0xFF8A2BE2);
context.drawTextWithShadow(mc.textRenderer, text, 16, 15, 0xFFFFFFFF);
}

private void renderModuleList(DrawContext context, MinecraftClient mc, int screenWidth) {
String[] modules = {"HUD", "TargetHUD", "Sprint", "FullBright"};
int y = 10;

for (String mod : modules) {
int textWidth = mc.textRenderer.getWidth(mod);
int x = screenWidth - textWidth - 16;

context.fill(x - 4, y, screenWidth - 10, y + 14, 0x99121218);
context.fill(screenWidth - 12, y, screenWidth - 10, y + 14, 0xFF8A2BE2);
context.drawTextWithShadow(mc.textRenderer, mod, x, y + 3, 0xFFE0E0E0);
y += 15;
}
}

private void renderPotions(DrawContext context, MinecraftClient mc, int screenHeight) {
Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
if (effects.isEmpty()) return;

int y = screenHeight / 2 - 20;
for (StatusEffectInstance effect : effects) {
String name = effect.getEffectType().value().getName().getString();
int seconds = effect.getDuration() / 20;
String label = name + " (" + seconds + "s)";
int width = mc.textRenderer.getWidth(label) + 10;

context.fill(10, y, 10 + width, y + 14, 0x99121218);
context.drawTextWithShadow(mc.textRenderer, label, 15, y + 3, 0xFFBB86FC);
y += 16;
}
}

private void renderArmor(DrawContext context, MinecraftClient mc, int screenWidth, int screenHeight) {
EquipmentSlot[] slots = {EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
int x = screenWidth / 2 + 12;
int y = screenHeight - 55;

for (EquipmentSlot slot : slots) {
ItemStack armor = mc.player.getEquippedStack(slot);
if (!armor.isEmpty()) {
context.drawItem(armor, x, y);
context.drawStackOverlay(mc.textRenderer, armor, x, y);
x += 18;
}
}
}
}