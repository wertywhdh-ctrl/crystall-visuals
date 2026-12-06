package ru.method.crystallvisual.screen.clickgui.components.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1074;
import net.minecraft.class_332;
import ru.method.crystallvisual.animation.Animation;
import ru.method.crystallvisual.api.setting.BooleanSetting;
import ru.method.crystallvisual.animation.Easing;
import ru.method.crystallvisual.util.MathUtils;
import ru.method.crystallvisual.api.setting.MultiSelectSetting;
import ru.method.crystallvisual.screen.clickgui.PitchDarkTheme;
import ru.method.crystallvisual.screen.clickgui.components.Component;
import ru.method.crystallvisual.utils.render.RenderUtil;
import ru.method.crystallvisual.utils.render.fonts.FontRenderer;

public class ListComponent
extends Component {
    private final MultiSelectSetting setting;
    private final Animation openAnimation = new Animation(180L, 1.0, false, Easing.aiT);
    private final Map<BooleanSetting, Animation> pickAnimations = new HashMap<BooleanSetting, Animation>();
    private boolean open;

    public ListComponent(MultiSelectSetting multiSelectSetting) {
        super(multiSelectSetting.getName());
        this.setting = multiSelectSetting;
        for (BooleanSetting booleanSetting : multiSelectSetting.jT()) {
            Animation animation = new Animation(180L, 1.0, false, Easing.aiT);
            animation.ae((Boolean)booleanSetting.jT());
            this.pickAnimations.put(booleanSetting, animation);
        }
        this.openAnimation.ae(false);
        this.addHeight = () -> Float.valueOf(this.openAnimation.rk() > 0.0f ? (float)((List)multiSelectSetting.jT()).size() * 14.0f * this.openAnimation.rk() : 0.0f);
        this.visible = multiSelectSetting::jS;
    }

    @Override
    public void render(class_332 class_3322, int n, int n2, float f) {
        this.openAnimation.i(this.open);
        Color color = PitchDarkTheme.TEXT_ACTIVE;
        String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
        String string2 = "(" + this.setting.ka().size() + "/" + ((List)this.setting.jT()).size() + ")";
        float f2 = FontRenderer.REGULAR.width(string2, PitchDarkTheme.SETTING_SIZE);
        float f3 = Math.max(0.0f, this.width - 12.0f - f2);
        float f4 = FontRenderer.REGULAR.width(string, PitchDarkTheme.SETTING_SIZE);
        boolean bl = MathUtils.c(this.x, this.y, this.width, this.height, n, n2);
        float f5 = this.getMarqueeOffset(f4, f3, bl);
        float f6 = this.x + 5.0f;
        RenderUtil.scissored(class_3322, f6, this.y, f3, this.height, () -> {
            FontRenderer.REGULAR.draw(class_3322.method_51448(), string, f6 - f5, this.y + 3.5f, PitchDarkTheme.SETTING_SIZE, color);
            if (f5 > 0.0f && f4 > f3) {
                FontRenderer.REGULAR.draw(class_3322.method_51448(), string, f6 - f5 + f4 + 12.0f, this.y + 3.5f, PitchDarkTheme.SETTING_SIZE, color);
            }
        });
        FontRenderer.REGULAR.draw(class_3322.method_51448(), string2, this.x + this.width - f2 - 5.0f, this.y + 3.5f, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_INACTIVE);
        if (this.openAnimation.rk() > 0.0f) {
            float f7 = this.height;
            for (BooleanSetting booleanSetting : this.setting.jT()) {
                Animation animation = this.pickAnimations.get(booleanSetting);
                animation.i((Boolean)booleanSetting.jT());
                boolean selected = (Boolean)booleanSetting.jT();
                if (selected) {
                    FontRenderer.BOLD.draw(class_3322.method_51448(), "\u2713", this.x + this.width - 14.0f, this.y + f7 + 3.5f, PitchDarkTheme.VALUE_SIZE, PitchDarkTheme.ACCENT_B);
                }
                FontRenderer.REGULAR.draw(class_3322.method_51448(), class_1074.method_4662((String)booleanSetting.getName(), (Object[])new Object[0]), this.x + 6.0f, this.y + f7 + 3.5f, PitchDarkTheme.SETTING_SIZE, selected ? PitchDarkTheme.TEXT_ACTIVE : PitchDarkTheme.TEXT_INACTIVE);
                f7 += 14.0f;
            }
        }
    }

    @Override
    public void mouseClicked(double d, double d2, int n) {
        if (MathUtils.c(this.x, this.y, this.width, this.height, (float)d, (float)d2) && n == 1) {
            boolean bl = this.open = !this.open;
        }
        if (this.openAnimation.rk() > 0.0f && n == 0) {
            float f = this.height;
            for (BooleanSetting booleanSetting : this.setting.jT()) {
                if (MathUtils.c(this.x, this.y + f, this.width, 14.0f, (float)d, (float)d2)) {
                    booleanSetting.a((Boolean)booleanSetting.jT() == false);
                    break;
                }
                f += 14.0f;
            }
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
