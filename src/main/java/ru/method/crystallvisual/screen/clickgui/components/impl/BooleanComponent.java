package ru.method.crystallvisual.screen.clickgui.components.impl;

import java.awt.Color;
import net.minecraft.class_1074;
import net.minecraft.class_332;
import ru.method.crystallvisual.animation.Animation;
import ru.method.crystallvisual.api.setting.BooleanSetting;
import ru.method.crystallvisual.animation.Easing;
import ru.method.crystallvisual.util.MathUtils;
import ru.method.crystallvisual.api.setting.TimedBooleanSetting;
import ru.method.crystallvisual.screen.clickgui.PitchDarkTheme;
import ru.method.crystallvisual.screen.clickgui.components.Component;
import ru.method.crystallvisual.utils.render.LinkGuiRenderContext;
import ru.method.crystallvisual.utils.render.RenderUtil;
import ru.method.crystallvisual.utils.render.fonts.FontRenderer;
import ru.method.crystallvisual.util.TextLayoutUtils;

public class BooleanComponent
extends Component {
    private final BooleanSetting setting;
    private final Animation toggleAnimation = new Animation(180L, 1.0, true, Easing.aiT);

    public BooleanComponent(BooleanSetting booleanSetting) {
        super(booleanSetting.getName());
        this.setting = booleanSetting;
        this.visible = booleanSetting::jS;
    }

    @Override
    public void render(class_332 class_3322, int n, int n2, float f) {
        this.toggleAnimation.i((Boolean)this.setting.jT());
        if (LinkGuiRenderContext.isActive()) {
            String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
            TextLayoutUtils.a(class_3322.method_51448(), string, this.x + 2.0f, this.y, this.width - 40.0f);
            TextLayoutUtils.i(class_3322.method_51448(), this.x + this.width - 34.0f, this.y + 4.5f, this.toggleAnimation.rk());
            return;
        }
        boolean bl = MathUtils.c(this.x, this.y, this.width, this.height, n, n2);
        float f2 = 0.0f;
        BooleanSetting booleanSetting = this.setting;
        if (booleanSetting instanceof TimedBooleanSetting) {
            f2 = ((TimedBooleanSetting)booleanSetting).ke();
        }
        String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
        float f3 = this.x + 4.0f + f2;
        float f4 = Math.max(0.0f, this.width - 30.0f - f2);
        float f5 = FontRenderer.REGULAR.width(string, PitchDarkTheme.SETTING_SIZE);
        float f6 = this.getMarqueeOffset(f5, f4, bl);
        RenderUtil.scissored(class_3322, f3, this.y, f4, this.height, () -> {
            FontRenderer.REGULAR.draw(class_3322.method_51448(), string, f3 - f6, this.y + 3.0f, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            if (f6 > 0.0f && f5 > f4) {
                FontRenderer.REGULAR.draw(class_3322.method_51448(), string, f3 - f6 + f5 + 12.0f, this.y + 3.0f, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            }
        });
        float f7 = this.x + this.width - 20.0f;
        float f8 = this.y + 3.5f;
        RenderUtil.drawSwitch(class_3322.method_51448(), f7, f8, 16.0f, 8.0f, this.toggleAnimation.rk(), (Boolean)this.setting.jT());
    }

    @Override
    public void mouseClicked(double d, double d2, int n) {
        if (LinkGuiRenderContext.isActive()) {
            if (MathUtils.c(this.x + this.width - 34.0f, this.y + 4.5f, 30.0f, 15.0f, (float)d, (float)d2) && n == 0) {
                this.setting.a((Boolean)this.setting.jT() == false);
            }
            return;
        }
        if (MathUtils.c(this.x + this.width - 20.0f, this.y + 3.5f, 16.0f, 8.0f, (float)d, (float)d2) && n == 0) {
            this.setting.a((Boolean)this.setting.jT() == false);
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
