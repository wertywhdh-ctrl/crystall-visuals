package ru.method.crystallvisual.ui;

import ru.method.crystallvisual.api.setting.Setting;

import ru.method.crystallvisual.api.setting.NamedOption;

public enum UiScaleMode
implements NamedOption  {
    qr("Default"),
    qs("Middle");
    private final String qt;

private UiScaleMode(String string2) {
        this.qt = string2;
    }

    @Override
    public String getName() {
        return this.qt;
    }

}

