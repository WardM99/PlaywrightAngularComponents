package be.ward.buttontoggle;

import be.ward.Component;
import com.microsoft.playwright.Locator;

import java.util.Map;
import java.util.stream.Stream;

abstract class ButtonToggle<E extends Enum<E>> extends Component {
    protected final Map<E, Locator> buttonToggleLocators;

    public ButtonToggle(Locator component, Map<E, Locator> buttonToggleLocators) {
        super(component);
        this.buttonToggleLocators = buttonToggleLocators;
    }

    public void selectValue(E value) {
        component.locator(
                buttonToggleLocators.get(value)
        ).click();
    }

    protected Stream<Locator> getSelectedLocators() {
        return this.component.locator("//mat-button-toggle/button").all().stream()
                .filter(locator -> locator.getAttribute("aria-checked").equalsIgnoreCase("true"));
    }
}
