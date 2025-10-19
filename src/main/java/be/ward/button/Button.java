package be.ward.button;

import be.ward.Component;
import com.microsoft.playwright.Locator;

public class Button extends Component {
    public Button(Locator component) {
        super(component);
    }

    public void click() {
        this.component.click();
    }

    public String getText() {
        return this.component.innerText();
    }
}
