package be.ward.buttontoggle;

import com.microsoft.playwright.Locator;

import java.util.Map;

public abstract class SingleSelectButtonToggle<E extends Enum<E>> extends ButtonToggle<E> {
    public SingleSelectButtonToggle(Locator component, Map<E, Locator> buttonToggleLocators) {
        super(component, buttonToggleLocators);
    }

    public E getSelectedValue() {
        return getSelectedLocators().findFirst()
                .map(locator ->
                    buttonToggleLocators.entrySet().stream()
                            .filter( entry -> entry.getValue().getAttribute("id").equals(locator.getAttribute("id")))
                            .map(Map.Entry::getKey)
                            .findFirst().orElseThrow()
                ).orElse(null);
    }
}
