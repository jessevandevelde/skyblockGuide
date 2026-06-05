package com.example.skyblockguide.client;

import com.example.skyblockguide.SkyblockGuideMod;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class SkyblockGuideScreen extends Screen {
    private static final int BACKDROP = 0xE80E1118;
    private static final int PANEL = 0xFF151A23;
    private static final int PANEL_HOVER = 0xFF202838;
    private static final int PANEL_MUTED = 0xFF10141C;
    private static final int TEXT_PRIMARY = 0xFFFFFFFF;
    private static final int TEXT_SECONDARY = 0xFFB8C0CC;
    private static final int TEXT_MUTED = 0xFF7E8796;
    private static final int ACCENT = 0xFF70D6FF;

    private View view = View.INTRO;
    private final List<Card> cards = new ArrayList<>();

    protected SkyblockGuideScreen() {
        super(Text.literal("Skyblock Guide"));
    }

    @Override
    protected void init() {
        rebuildCards();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        rebuildCards();
    }

    private void rebuildCards() {
        cards.clear();

        if (view == View.INTRO) {
            int cardWidth = Math.min(560, this.width - 56);
            int cardHeight = 170;
            int x = (this.width - cardWidth) / 2;
            int y = (this.height - cardHeight) / 2;
            cards.add(new Card(
                    x,
                    y,
                    cardWidth,
                    cardHeight,
                    "Start Introduction",
                    "First steps",
                    "Begin with a quick path into Skyblock basics.",
                    "Open the starter route, learn what matters first, and avoid wandering through menus.",
                    "START",
                    0xFF70D6FF,
                    () -> {
                        view = View.SKILLS;
                        rebuildCards();
                    }
            ));
            return;
        }

        int cardWidth = Math.min(620, this.width - 48);
        int cardHeight = this.height < 520 ? 64 : 72;
        int gap = 8;
        int startX = (this.width - cardWidth) / 2;
        int totalHeight = 5 * cardHeight + 4 * gap;
        int startY = Math.max(82, (this.height - totalHeight) / 2 + 24);

        addSkillCard(startX, startY, cardWidth, cardHeight, 0, gap,
                "Foraging", "Axe route", "Axe", "Gather wood, unlock collections, and build early coins.",
                "Best if you want a calm start with simple routes and clear upgrades.", 0xFF72D572);
        addSkillCard(startX, startY, cardWidth, cardHeight, 1, gap,
                "Combat", "Sword route", "Sword", "Learn damage basics, mobs, armor, and first upgrades.",
                "Best if you want faster action, stronger gear, and early monster goals.", 0xFFFF6B6B);
        addSkillCard(startX, startY, cardWidth, cardHeight, 2, gap,
                "Farming", "Hoe route", "Hoe", "Start crops, garden progress, and steady money routes.",
                "Best if you like repeatable progress and reliable coins over time.", 0xFFFFD166);
        addSkillCard(startX, startY, cardWidth, cardHeight, 3, gap,
                "Mining", "Pickaxe route", "Pickaxe", "Mine smarter with ores, commissions, and gear goals.",
                "Best if you want long-term progression, upgrades, and resource planning.", 0xFF8EA7FF);
        addSkillCard(startX, startY, cardWidth, cardHeight, 4, gap,
                "Fishing", "Rod route", "Rod", "Catch sea creatures, level safely, and choose early rods.",
                "Best if you want a slower path with collection unlocks and event potential.", 0xFF64D2FF);
    }

    private void addSkillCard(int startX, int startY, int width, int height, int index, int gap,
                              String title, String subtitle, String icon, String description, String detail, int accent) {
        cards.add(new Card(
                startX,
                startY + index * (height + gap),
                width,
                height,
                title,
                subtitle,
                description,
                detail,
                icon,
                accent,
                () -> SkyblockGuideMod.LOGGER.info("Selected {} guide.", title)
        ));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, BACKDROP);
        drawSoftBackground(context);

        if (view == View.INTRO) {
            drawIntroHeader(context);
        } else {
            drawSkillHeader(context);
        }

        for (Card card : cards) {
            drawCard(context, card, card.contains(mouseX, mouseY));
        }
    }

    private void drawSoftBackground(DrawContext context) {
        context.fill(0, 0, this.width, 74, 0x6618202C);
        context.fill(0, this.height - 70, this.width, this.height, 0x55101824);
        context.fill(28, 28, 84, this.height - 28, 0x221B2430);
        context.fill(this.width - 84, 28, this.width - 28, this.height - 28, 0x1E243044);
        context.fill(this.width / 2 - 160, 28, this.width / 2 + 160, 31, ACCENT);
    }

    private void drawIntroHeader(DrawContext context) {
        context.drawCenteredTextWithShadow(this.textRenderer, "Skyblock Guide", this.width / 2, 56, TEXT_PRIMARY);
        context.drawCenteredTextWithShadow(this.textRenderer, "A cleaner way to choose what to learn next.", this.width / 2, 74, TEXT_SECONDARY);
    }

    private void drawSkillHeader(DrawContext context) {
        int panelWidth = Math.min(660, this.width - 32);
        int panelX = (this.width - panelWidth) / 2;
        context.fill(panelX, 38, panelX + panelWidth, 74, 0x7711141C);
        context.drawTextWithShadow(this.textRenderer, "What are you interested in learning first?", panelX + 16, 47, TEXT_PRIMARY);
        context.drawTextWithShadow(this.textRenderer, "Choose one path. The next screen will turn it into steps, gear, and goals.", panelX + 16, 61, TEXT_SECONDARY);
    }

    private void drawCard(DrawContext context, Card card, boolean hovered) {
        int background = hovered ? PANEL_HOVER : PANEL;
        int shadowOffset = hovered ? 4 : 2;
        context.fill(card.x + shadowOffset, card.y + shadowOffset, card.x + card.width + shadowOffset, card.y + card.height + shadowOffset, 0x44000000);
        context.fill(card.x, card.y, card.x + card.width, card.y + card.height, background);
        context.fill(card.x, card.y, card.x + 7, card.y + card.height, card.accent);
        context.fill(card.x + 7, card.y, card.x + card.width, card.y + 1, 0x40FFFFFF);
        context.fill(card.x + 7, card.y + card.height - 1, card.x + card.width, card.y + card.height, 0x77000000);

        if (view == View.INTRO) {
            drawIntroCardContent(context, card, hovered);
            return;
        }

        int iconSize = 46;
        int iconX = card.x + 20;
        int iconY = card.y + (card.height - iconSize) / 2;
        context.fill(iconX, iconY, iconX + iconSize, iconY + iconSize, PANEL_MUTED);
        context.fill(iconX, iconY, iconX + iconSize, iconY + 3, card.accent);
        context.fill(iconX + iconSize - 3, iconY, iconX + iconSize, iconY + iconSize, 0x22000000);
        context.drawCenteredTextWithShadow(this.textRenderer, card.icon, iconX + iconSize / 2, iconY + 18, card.accent);

        int contentX = iconX + iconSize + 16;
        context.drawTextWithShadow(this.textRenderer, card.title, contentX, card.y + 14, TEXT_PRIMARY);
        context.drawTextWithShadow(this.textRenderer, card.subtitle, contentX + 92, card.y + 14, card.accent);
        context.drawTextWithShadow(this.textRenderer, card.description, contentX, card.y + 30, TEXT_SECONDARY);

        int detailY = card.y + card.height - 20;
        int detailMax = card.width - (contentX - card.x) - 92;
        drawClippedText(context, card.detail, contentX, detailY, detailMax, TEXT_MUTED);

        int actionX = card.x + card.width - 74;
        int actionY = card.y + card.height / 2 - 10;
        context.fill(actionX, actionY, actionX + 54, actionY + 20, hovered ? card.accent : 0x33111111);
        context.drawCenteredTextWithShadow(this.textRenderer, "Open", actionX + 27, actionY + 6, hovered ? 0xFF0E1118 : TEXT_SECONDARY);

        if (hovered) {
            context.fill(card.x + 7, card.y + card.height - 3, card.x + card.width, card.y + card.height, card.accent);
        }
    }

    private void drawIntroCardContent(DrawContext context, Card card, boolean hovered) {
        context.fill(card.x, card.y, card.x + card.width, card.y + 1, 0x33FFFFFF);
        context.fill(card.x, card.y + card.height - 1, card.x + card.width, card.y + card.height, 0x66000000);

        int iconSize = 54;
        int iconX = card.x + card.width - iconSize - 18;
        int iconY = card.y + 24;
        context.fill(iconX, iconY, iconX + iconSize, iconY + iconSize, PANEL_MUTED);
        context.fill(iconX, iconY, iconX + iconSize, iconY + 3, card.accent);
        context.drawCenteredTextWithShadow(this.textRenderer, card.icon, iconX + iconSize / 2, iconY + iconSize / 2 - 4, card.accent);

        context.drawTextWithShadow(this.textRenderer, card.subtitle, card.x + 22, card.y + 22, card.accent);
        context.drawTextWithShadow(this.textRenderer, card.title, card.x + 22, card.y + 40, TEXT_PRIMARY);
        drawWrappedText(context, card.description, card.x + 22, card.y + 64, card.width - 120, TEXT_SECONDARY);
        drawWrappedText(context, card.detail, card.x + 22, card.y + 98, card.width - 90, TEXT_MUTED);

        if (hovered) {
            context.fill(card.x + 22, card.y + card.height - 18, card.x + card.width - 22, card.y + card.height - 15, card.accent);
        }
    }

    private void drawWrappedText(DrawContext context, String text, int x, int y, int maxWidth, int color) {
        StringBuilder line = new StringBuilder();
        int lineY = y;

        for (String word : text.split(" ")) {
            String next = line.isEmpty() ? word : line + " " + word;
            if (this.textRenderer.getWidth(next) > maxWidth && !line.isEmpty()) {
                context.drawTextWithShadow(this.textRenderer, line.toString(), x, lineY, color);
                line = new StringBuilder(word);
                lineY += 12;
            } else {
                line = new StringBuilder(next);
            }
        }

        if (!line.isEmpty()) {
            context.drawTextWithShadow(this.textRenderer, line.toString(), x, lineY, color);
        }
    }

    private void drawClippedText(DrawContext context, String text, int x, int y, int maxWidth, int color) {
        String clipped = text;
        while (this.textRenderer.getWidth(clipped) > maxWidth && clipped.length() > 4) {
            clipped = clipped.substring(0, clipped.length() - 4) + "...";
        }

        context.drawTextWithShadow(this.textRenderer, clipped, x, y, color);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) {
            return super.mouseClicked(click, doubled);
        }

        for (Card card : cards) {
            if (card.contains(click.x(), click.y())) {
                card.action.run();
                return true;
            }
        }

        return super.mouseClicked(click, doubled);
    }

    private enum View {
        INTRO,
        SKILLS
    }

    private record Card(int x, int y, int width, int height, String title, String subtitle, String description,
                        String detail, String icon, int accent, Runnable action) {
        private boolean contains(double mouseX, double mouseY) {
            return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
        }
    }
}
