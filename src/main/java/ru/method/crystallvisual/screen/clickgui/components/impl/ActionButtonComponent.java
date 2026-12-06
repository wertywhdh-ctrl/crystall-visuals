package ru.method.crystallvisual.screen.clickgui.components.impl;

import java.awt.Color;
import net.minecraft.class_1074;
import net.minecraft.class_332;
import ru.method.crystallvisual.api.setting.ButtonSetting;
import ru.method.crystallvisual.util.MathUtils;
import ru.method.crystallvisual.screen.clickgui.PitchDarkTheme;
import ru.method.crystallvisual.screen.clickgui.components.Component;
import ru.method.crystallvisual.utils.render.RenderUtil;
import ru.method.crystallvisual.utils.render.fonts.FontRenderer;

public class ActionButtonComponent
extends Component {
    private static final float BUTTON_HEIGHT = 15.0f;
    private final ButtonSetting setting;

    public ActionButtonComponent(ButtonSetting buttonSetting) {
        super(buttonSetting.getName());
        this.setting = buttonSetting;
        this.addHeight = () -> Float.valueOf(4.0f);
        this.visible = buttonSetting::jS;
    }

    @Override
    public void render(class_332 class_3322, int n, int n2, float f) {
        float f2 = this.x + 4.0f;
        float f3 = this.y + 2.0f;
        float f4 = this.width - 8.0f;
        boolean bl = MathUtils.c(f2, f3, f4, BUTTON_HEIGHT, n, n2);
        RenderUtil.roundedRect(class_3322.method_51448(), f2, f3, f4, BUTTON_HEIGHT, 5.0f, bl ? PitchDarkTheme.HOVER : PitchDarkTheme.CARD_BG);
        if (bl) {
            RenderUtil.outline(class_3322.method_51448(), f2, f3, f4, BUTTON_HEIGHT, 5.0f, 1.0f, PitchDarkTheme.ACCENT_B);
        } else {
            RenderUtil.outline(class_3322.method_51448(), f2, f3, f4, BUTTON_HEIGHT, 5.0f, 1.0f, PitchDarkTheme.OUTLINE);
        }
        String string = class_1074.method_4662((String)this.setting.jX(), (Object[])new Object[0]);
        float f5 = 7.2f;
        float f6 = FontRenderer.BOLD.width(string, f5);
        float f7 = FontRenderer.BOLD.height(f5);
        FontRenderer.BOLD.draw(class_3322.method_51448(), string, f2 + (f4 - f6) / 2.0f, f3 + (BUTTON_HEIGHT - f7) / 2.0f - 0.5f, f5, bl ? PitchDarkTheme.ACCENT_B : PitchDarkTheme.TEXT_ACTIVE);
    }

    @Override
    public void mouseClicked(double d, double d2, int n) {
        if (n != 0) {
            return;
        }
        if (MathUtils.c(this.x + 4.0f, this.y + 2.0f, this.width - 8.0f, BUTTON_HEIGHT, (float)d, (float)d2)) {
            this.setting.run();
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

    @Override
    public float getLayoutHeight() {
        return 19.0f;
    }
}
