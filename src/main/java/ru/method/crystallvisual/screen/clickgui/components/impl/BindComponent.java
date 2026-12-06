package ru.method.crystallvisual.screen.clickgui.components.impl;

import java.awt.Color;
import net.minecraft.class_1074;
import net.minecraft.class_124;
import net.minecraft.class_332;
import ru.method.crystallvisual.CrystallVisual;
import ru.method.crystallvisual.animation.Animation;
import ru.method.crystallvisual.modules.impl.combat.AutoSwapModule;
import ru.method.crystallvisual.api.setting.BindSetting;
import ru.method.crystallvisual.command.ChatOutput;
import ru.method.crystallvisual.animation.Easing;
import ru.method.crystallvisual.input.KeyBind;
import ru.method.crystallvisual.util.MathUtils;
import ru.method.crystallvisual.api.setting.Setting;
import ru.method.crystallvisual.util.TextLayoutUtils;
import ru.method.crystallvisual.screen.clickgui.PitchDarkTheme;
import ru.method.crystallvisual.screen.clickgui.components.Component;
import ru.method.crystallvisual.utils.render.LinkGuiRenderContext;
import ru.method.crystallvisual.utils.render.RenderUtil;
import ru.method.crystallvisual.utils.render.fonts.FontRenderer;

public class BindComponent
extends Component {
    private final BindSetting setting;
    private boolean binding;
    private final Animation hoverAnimation = new Animation(140L, 1.0, false, Easing.aiT);

    public BindComponent(BindSetting bindSetting) {
        super(bindSetting.getName());
        this.setting = bindSetting;
        this.visible = bindSetting::jS;
    }

    @Override
    public void render(class_332 class_3322, int n, int n2, float f) {
        float f2 = this.x + this.width - 44.0f;
        float f3 = this.y + 2.0f;
        float f4 = 40.0f;
        float f5 = this.height - 4.0f;
        boolean bl = MathUtils.c(f2, f3, f4, f5, n, n2);
        this.hoverAnimation.i(bl || this.binding);
        if (LinkGuiRenderContext.isActive()) {
            String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
            TextLayoutUtils.a(class_3322.method_51448(), string, this.x + 2.0f, this.y, this.width - 52.0f);
            String string2 = this.getBindText();
            string2 = this.fitText(string2, f4 - 8.0f);
            TextLayoutUtils.a(class_3322.method_51448(), string2, f2, this.y + 3.0f, f4, 18.0f, Math.max(this.hoverAnimation.rk(), this.binding ? 1.0f : 0.0f));
            return;
        }
        String string = class_1074.method_4662((String)this.setting.getName(), (Object[])new Object[0]);
        float f6 = FontRenderer.REGULAR.width(string, PitchDarkTheme.SETTING_SIZE);
        float f7 = Math.max(0.0f, this.width - 52.0f);
        boolean bl2 = MathUtils.c(this.x, this.y, this.width, this.height, n, n2);
        float f8 = this.getMarqueeOffset(f6, f7, bl2);
        float f9 = this.y + (this.height - FontRenderer.REGULAR.height(PitchDarkTheme.SETTING_SIZE)) / 2.0f;
        RenderUtil.scissored(class_3322, this.x + 4.0f, this.y, f7, this.height, () -> {
            FontRenderer.REGULAR.draw(class_3322.method_51448(), string, this.x + 4.0f - f8, f9, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            if (f8 > 0.0f && f6 > f7) {
                FontRenderer.REGULAR.draw(class_3322.method_51448(), string, this.x + 4.0f - f8 + f6 + 12.0f, f9, PitchDarkTheme.SETTING_SIZE, PitchDarkTheme.TEXT_ACTIVE);
            }
        });
        RenderUtil.roundedRect(class_3322.method_51448(), f2, f3, f4, f5, 5.0f, this.binding ? PitchDarkTheme.HOVER : (bl ? PitchDarkTheme.HOVER : PitchDarkTheme.CARD_BG));
        if (this.binding) {
            RenderUtil.glow(class_3322.method_51448(), f2, f3, f4, f5, 5.0f, PitchDarkTheme.ACCENT_B, 3.0f);
        }
        RenderUtil.outline(class_3322.method_51448(), f2, f3, f4, f5, 5.0f, 1.0f, this.binding ? PitchDarkTheme.ACCENT_B : PitchDarkTheme.OUTLINE);
        String string3 = this.getBindText();
        string3 = this.fitText(string3, f4 - 8.0f);
        float f10 = FontRenderer.BOLD.width(string3, PitchDarkTheme.VALUE_SIZE);
        float f11 = FontRenderer.BOLD.height(PitchDarkTheme.VALUE_SIZE);
        float f12 = f2 + (f4 - f10) / 2.0f;
        float f13 = f3 + (f5 - f11) / 2.0f;
        Color color = this.binding ? PitchDarkTheme.TEXT_ACTIVE : (bl ? PitchDarkTheme.TEXT_ACTIVE : PitchDarkTheme.TEXT_INACTIVE);
        FontRenderer.BOLD.draw(class_3322.method_51448(), string3, f12, f13, PitchDarkTheme.VALUE_SIZE, color);
    }

    private String getBindText() {
        int n;
        int n2;
        if (this.binding) {
            return "...";
        }
        if (!((KeyBind)this.setting.jT()).jW() && (n2 = ((KeyBind)this.setting.jT()).c()) <= -95 && n2 >= -120 && (n = n2 + 100) >= 0) {
            ((KeyBind)this.setting.jT()).ah(n);
            ((KeyBind)this.setting.jT()).u(true);
        }
        if ((n2 = ((KeyBind)this.setting.jT()).c()) == -1) {
            return "None";
        }
        if (((KeyBind)this.setting.jT()).jW()) {
            return switch (n2) {
                case 1000 -> "Wheel+";
                case 1001 -> "Wheel-";
                case 0 -> "LMB";
                case 1 -> "RMB";
                case 2 -> "MMB";
                default -> "MB" + (n2 + 1);
            };
        }
        return ((KeyBind)this.setting.jT()).toString();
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
        float f;
        float f2 = 40.0f;
        float f3 = this.x + this.width - 44.0f;
        float f4 = LinkGuiRenderContext.isActive() ? this.y + 3.0f : this.y + 2.0f;
        float f5 = f = LinkGuiRenderContext.isActive() ? 18.0f : this.height - 4.0f;
        if (MathUtils.c(f3, f4, f2, f, (float)d, (float)d2) && n == 0) {
            this.binding = !this.binding;
        } else if (this.binding && n != 0) {
            if (this.isAutoSwapConflict(n, true)) {
                ChatOutput.cG(String.valueOf(class_124.field_1061) + "\u0417\u0430\u043d\u044f\u0442\u043e \u043a\u043e\u043b\u0435\u0441\u043e\u043c \u0430\u0432\u0442\u043e\u0441\u0432\u0430\u043f\u0430");
                this.binding = false;
                return;
            }
            ((KeyBind)this.setting.jT()).ah(n);
            ((KeyBind)this.setting.jT()).u(true);
            this.binding = false;
        } else if (this.binding) {
            this.binding = false;
        }
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3, double d4) {
        int n;
        if (!this.binding || d4 == 0.0) {
            return false;
        }
        int n2 = n = d4 > 0.0 ? 1000 : 1001;
        if (this.isAutoSwapConflict(n, true)) {
            ChatOutput.cG(String.valueOf(class_124.field_1061) + "\u0417\u0430\u043d\u044f\u0442\u043e \u043a\u043e\u043b\u0435\u0441\u043e\u043c \u0430\u0432\u0442\u043e\u0441\u0432\u0430\u043f\u0430");
            this.binding = false;
            return true;
        }
        ((KeyBind)this.setting.jT()).ah(n);
        ((KeyBind)this.setting.jT()).u(true);
        this.binding = false;
        return true;
    }

    @Override
    public void keyPressed(int n, int n2, int n3) {
        if (this.binding) {
            if (n == 256 || n == 261) {
                ((KeyBind)this.setting.jT()).ah(-1);
                ((KeyBind)this.setting.jT()).u(false);
            } else {
                if (this.isAutoSwapConflict(n, false)) {
                    ChatOutput.cG(String.valueOf(class_124.field_1061) + "\u0417\u0430\u043d\u044f\u0442\u043e \u043a\u043e\u043b\u0435\u0441\u043e\u043c \u0430\u0432\u0442\u043e\u0441\u0432\u0430\u043f\u0430");
                    this.binding = false;
                    return;
                }
                ((KeyBind)this.setting.jT()).ah(n);
                ((KeyBind)this.setting.jT()).u(false);
            }
            this.binding = false;
        }
    }

    @Override
    public void keyReleased(int n, int n2, int n3) {
    }

    @Override
    public void charTyped(char c, int n) {
    }

    @Override
    public void onClose() {
        this.binding = false;
    }

    @Override
    public boolean isBinding() {
        return this.binding;
    }

    private boolean isAutoSwapConflict(int n, boolean bl) {
        if (!this.isHelperBindSetting(this.setting.getName())) {
            return false;
        }
        KeyBind keyBind = this.getAutoSwapBind();
        if (keyBind == null || keyBind.isEmpty()) {
            return false;
        }
        if (keyBind.jW() != bl) {
            return false;
        }
        return keyBind.c() == n;
    }

    private boolean isHelperBindSetting(String string) {
        return string.startsWith("settings.funtimehelper.") || string.startsWith("settings.hwhelper.") || string.startsWith("settings.rwhelper.");
    }

    private KeyBind getAutoSwapBind() {
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        if (crystallVisual == null) {
            return null;
        }
        AutoSwapModule autoSwapModule = crystallVisual.getModuleManager().getModule(AutoSwapModule.class);
        if (autoSwapModule == null) {
            return null;
        }
        for (Setting<?> setting : autoSwapModule.getSettings()) {
            BindSetting bindSetting;
            if (!(setting instanceof BindSetting) || !"settings.autoswap.key".equals((bindSetting = (BindSetting)setting).getName())) continue;
            return (KeyBind)bindSetting.jT();
        }
        return null;
    }
}
