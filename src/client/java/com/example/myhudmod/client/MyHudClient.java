int curY = y + headerHeight + 4;
        for (MobEffectInstance effect : effects) {
            String name = getEffectFullName(effect);
            String time = formatDuration(effect.getDuration());

            graphics.fill(x + 8, curY + 2, x + 12, curY + 6, 0xFFA882FF);
            graphics.drawString(mc.font, name, x + 16, curY, 0xFFEAEAEA, false);

            int timeW = mc.font.width(time);
            int timeX = x + maxWidth - timeW - 7;
            drawDivider(graphics, timeX - 5, curY - 1, 10);
            graphics.drawString(mc.font, time, timeX, curY, 0xFFB8B8B8, false);

            curY += rowHeight;
        }
    }

    private void renderMiniInventory(GuiGraphics graphics, Minecraft mc, int screenWidth, int screenHeight) {
        int slotSize = 11;
        int padding = 3;
        int cols = 9;
        int rows = 3;

        int boxWidth = cols * slotSize + padding * 2;
        int boxHeight = rows * slotSize + padding * 2;
        int x = (screenWidth / 2) - (boxWidth / 2);
        int y = screenHeight - 82;

        drawRoundedPanel(graphics, x, y, boxWidth, boxHeight, 0x95141218, 0x26FFFFFF);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int slotIndex = 9 + row * 9 + col;
                ItemStack stack = mc.player.getInventory().getItem(slotIndex);
                if (!stack.isEmpty()) {
                    int itemX = x + padding + col * slotSize;
                    int itemY = y + padding + row * slotSize;

                    graphics.pose().pushMatrix();
                    graphics.pose().translate(itemX, itemY);
                    graphics.pose().scale(0.65f, 0.65f);
                    graphics.renderItem(stack, 0, 0);
                    graphics.renderItemDecorations(mc.font, stack, 0, 0);
                    graphics.pose().popMatrix();
                }
            }
        }
    }

    private void drawRoundedPanel(GuiGraphics g, int x, int y, int w, int h, int bgColor, int borderColor) {
        int r = 3;
        g.fill(x + r, y, x + w - r, y + h, bgColor);
        g.fill(x, y + r, x + r, y + h - r, bgColor);
        g.fill(x + w - r, y + r, x + w, y + h - r, bgColor);
        g.fill(x + 1, y + 1, x + r, y + r, bgColor);
        g.fill(x + w - r, y + 1, x + w - 1, y + r, bgColor);
        g.fill(x + 1, y + h - r, x + r, y + h - 1, bgColor);
        g.fill(x + w - r, y + h - r, x + w - 1, y + h - 1, bgColor);

        g.fill(x + r, y, x + w - r, y + 1, borderColor);
        g.fill(x + r, y + h - 1, x + w - r, y + h, borderColor);
        g.fill(x, y + r, x + 1, y + h - r, borderColor);
        g.fill(x + w - 1, y + r, x + w, y + h - r, borderColor);
    }

    private void drawDivider(GuiGraphics g, int x, int y, int h) {
        g.fill(x, y, x + 1, y + h, 0x38FFFFFF);
    }

    private String getEffectFullName(MobEffectInstance effect) {
        String name = effect.getEffect().value().getDisplayName().getString();
        int amp = effect.getAmplifier();
        if (amp > 0) {
            return name + " " + (amp + 1);
        }
        return name;
    }

    private String formatDuration(int ticks) {
        int totalSec = ticks / 20;
        if (totalSec >= 60) {
            int min = totalSec / 60;
            int sec = totalSec % 60;
            return min + ":" + (sec < 10 ? "0" : "") + sec;
        }
        return totalSec + "s";
    }
}
