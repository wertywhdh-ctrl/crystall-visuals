package ru.method.crystallvisual.screen.clickgui.components.impl;

import java.awt.Color;
import net.minecraft.class_1074;
import net.minecraft.class_332;
import ru.method.crystallvisual.animation.Animation;
import ru.method.crystallvisual.animation.Easing;
import ru.method.crystallvisual.api.setting.EnumSetting;
import ru.method.crystallvisual.util.MathUtils;
import ru.method.crystallvisual.api.setting.NamedOption;
import ru.method.crystallvisual.screen.clickgui.PitchDarkTheme;
import ru.method.crystallvisual.screen.clickgui.components.Component;
import ru.method.crystallvisual.utils.render.RenderUtil;
import ru.method.crystallvisual.utils.render.fonts.FontRenderer;

public class EnumButtonComponent
extends Component {
    private final EnumSetting<?> setting;
    private final Animation hoverAnimation = new Animation(140L, 1.0, false, Easing.aiT);

    public EnumButtonComponent(EnumSetting<?> enumSetting) {
        super(enumSetting.getName());
        this.setting = enumSetting;
        this.visible = enumSetting::jS;
    }

    @Override
    public void render(class_332 class_3322, int n, int n2, float f) {
        float f2 = 44.0f;
        float f3 = this.x + this.width - 48.0f;
        float f4 = this.y + 2.0f;
        float f5 = this.height - 4.0f;
        boolean bl = MathUtils.c(f3, f4, f2, f5, n, n2);
        this.hoverAnimation.i(bl);
        String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
        float f6 = FontRenderer.REGULAR.width(string, PitchDarkTheme.SETTING_SIZE);
        float f7 = Math.max(0.0f, this.width - 54.0f);
        boolean bl2 = MathUtils.c(this.x, this.y, this.width, this.height, n, n2);
        float f8 = this.getMarqueeOffset(f6, f7, bl2);
        float f9 = this.y + (this.height - FontRenderer.REGULAR.height(PitchDarkTheme.SETTING_SIZE)) / 2.0f + 1.0f;
        RenderUtil.scissored(class_3322, this.x + 4.0f, this.y, f7, this.height, () -> {
            FontRenderer.REGULAR.draw(class_3322.method_51448(), string, this.x + 4.0f - f8, f9, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            if (f8 > 0.0f && f6 > f7) {
                FontRenderer.REGULAR.draw(class_3322.method_51448(), string, this.x + 4.0f - f8 + f6 + 12.0f, f9, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            }
        });
        RenderUtil.roundedRect(class_3322.method_51448(), f3, f4, f2, f5, 5.0f, bl ? PitchDarkTheme.HOVER : PitchDarkTheme.CARD_BG);
        RenderUtil.outline(class_3322.method_51448(), f3, f4, f2, f5, 5.0f, 1.0f, bl ? PitchDarkTheme.ACCENT_B : PitchDarkTheme.OUTLINE);
        String string2 = class_1074.method_4662((String)((NamedOption)this.setting.jT()).getName(), (Object[])new Object[0]);
        string2 = this.fitText(string2, f2 - 8.0f);
        float f10 = FontRenderer.BOLD.width(string2, PitchDarkTheme.VALUE_SIZE);
        float f11 = FontRenderer.BOLD.height(PitchDarkTheme.VALUE_SIZE);
        float f12 = f3 + (f2 - f10) / 2.0f;
        float f13 = f4 + (f5 - f11) / 2.0f + 1.0f;
        FontRenderer.BOLD.draw(class_3322.method_51448(), string2, f12, f13, PitchDarkTheme.VALUE_SIZE, bl ? PitchDarkTheme.ACCENT_B : PitchDarkTheme.TEXT_ACTIVE);
    }

    private String fitText(String string, float f) {
        if (FontRenderer.BOLD.width(string, PitchDarkTheme.VALUE_SIZE) <= f) {
            return string;
        }
        String string2 = "...";
        float f2 = FontRenderer.BOLD.width(string2, PitchDarkTheme.VALUE_SIZE);
        String string3 = string;
        while (string3.length() > 1 && FontRenderer.BOLD.width(string3, PitchDarkTheme.VALUE_SIZE) + f2 > f) {
            string3 = string3.substring(0, string3.length() - 1);
        }
        return string3 + string2;
    }

    @Override
    public void mouseClicked(double d, double d2, int n) {
        if (n == 0 && MathUtils.c(this.x + this.width - 48.0f, this.y + 2.0f, 44.0f, this.height - 4.0f, (float)d, (float)d2)) {
            this.setting.jY();
        }
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
    }

    @Override
    public void keyPressed(int n, int n2, int n3) {
    }

    @Override
    public void keyReleased(int n, int n2, int n3) {
    }

    @Override
    public void charTyped(char c, int n) {
    }
}
