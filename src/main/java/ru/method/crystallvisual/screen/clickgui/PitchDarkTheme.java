package ru.method.crystallvisual.screen.clickgui;

import java.awt.Color;
import ru.method.crystallvisual.utils.render.RenderUtil;

/**
 * Pitch Dark palette (Pulse Visuals style) — dense, fully opaque dark theme.
 */
public final class PitchDarkTheme {
    // Surfaces (opaque).
    public static final Color PANEL_BG = new Color(0x0D, 0x0E, 0x12, 255);
    public static final Color CARD_BG = new Color(0x14, 0x16, 0x1D, 255);
    public static final Color HOVER = new Color(0x1C, 0x1F, 0x29, 255);
    public static final Color OUTLINE = new Color(0x23, 0x26, 0x34, 255);

    // Accent gradient #6366F1 -> #8B5CF6.
    public static final Color ACCENT_A = new Color(0x63, 0x66, 0xF1, 255);
    public static final Color ACCENT_B = new Color(0x8B, 0x5C, 0xF6, 255);

    // Text.
    public static final Color TEXT_ACTIVE = new Color(0xF8, 0xFA, 0xFC, 255);
    public static final Color TEXT_INACTIVE = new Color(0x8E, 0x95, 0xA9, 255);

    // Radii.
    public static final float PANEL_RADIUS = 8.0f;
    public static final float CARD_RADIUS = 5.0f;

    // Typography scale.
    public static final float TITLE_SIZE = 9.0f;
    public static final float SETTING_SIZE = 7.5f;
    public static final float VALUE_SIZE = 7.0f;

    private PitchDarkTheme() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Color accent(float t) {
        return RenderUtil.mix(ACCENT_A, ACCENT_B, t);
    }

    public static Color text(float alpha) {
        return new Color(TEXT_ACTIVE.getRed(), TEXT_ACTIVE.getGreen(), TEXT_ACTIVE.getBlue(), (int)(255.0f * alpha));
    }

    public static Color inactive(float alpha) {
        return new Color(TEXT_INACTIVE.getRed(), TEXT_INACTIVE.getGreen(), TEXT_INACTIVE.getBlue(), (int)(255.0f * alpha));
    }
}
