package be.ward.buttontoggle;

import com.microsoft.playwright.Locator;

import java.util.List;
import java.util.Map;

public abstract class MultiSelectButtonToggle<E extends Enum<E>> extends ButtonToggle<E> {
    public MultiSelectButtonToggle(Locator component, Map<E, Locator> buttonToggleLocators) {
        super(component, buttonToggleLocators);
    }

    public List<E> getSelectedValues() {
        return getSelectedLocators()
                .map(locator ->
                        buttonToggleLocators.entrySet().stream()
                                .filter(entry -> entry.getValue().getAttribute("id").equals(locator.getAttribute("id")))
                                .map(Map.Entry::getKey)
                                .findFirst().orElseThrow()
                )
                .toList();
    }
}
