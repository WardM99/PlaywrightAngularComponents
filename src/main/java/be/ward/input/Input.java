package be.ward.input;

import be.ward.Component;
import com.microsoft.playwright.Locator;

import java.util.List;

public class Input extends Component {
    private final Locator inputFieldLocator;
    private final Locator hintFieldLocator;
    private final Locator errorFieldLocator;

    public Input(Locator component) {
        super(component);
        this.inputFieldLocator = component.locator("//input");
        this.hintFieldLocator = component.locator("//mat-hint");
        this.errorFieldLocator = component.locator("//mat-error");
    }

    public Input clear() {
        this.inputFieldLocator.clear();
        return this;
    }

    public Input blur() {
        this.inputFieldLocator.blur();
        return this;
    }

    public Input appendText(String text) {
        this.inputFieldLocator.pressSequentially(text);
        return this;
    }

    public Input fill(String text) {
        this.inputFieldLocator.clear();
        this.inputFieldLocator.pressSequentially(text);
        return this;
    }

    public String getText() {
        return this.inputFieldLocator.inputValue();
    }

    public List<String> getHints() {
        return this.hintFieldLocator.all().stream()
                .map(Locator::innerText)
                .toList();
    }

    public String getError() {
        if (!this.errorFieldLocator.isVisible()) {
            return null;
        }
        return this.errorFieldLocator.innerText();
    }
}
