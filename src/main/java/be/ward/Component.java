package be.ward;

import com.microsoft.playwright.Locator;

public abstract class Component {
    protected final Locator component;

    protected Component(Locator component) {
        this.component = component;
    }

    public boolean isVisible() {
        return this.component.isVisible();
    }

    public boolean isDisabled() {
        return this.component.isDisabled();
    }
}
