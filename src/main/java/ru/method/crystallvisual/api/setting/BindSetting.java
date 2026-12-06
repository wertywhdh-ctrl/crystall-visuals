package ru.method.crystallvisual.api.setting;

import java.util.function.Supplier;
import ru.method.crystallvisual.input.KeyBind;
import ru.method.crystallvisual.api.setting.Setting;

public class BindSetting
extends Setting<KeyBind> {
    public BindSetting(String string, KeyBind keyBind) {
        super(string, keyBind);
    }

    public BindSetting(String string, KeyBind keyBind, Supplier<Boolean> supplier) {
        super(string, keyBind, supplier);
    }
}

