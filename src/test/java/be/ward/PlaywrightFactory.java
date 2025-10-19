package be.ward;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(true)
                        .setSlowMo(50)
        );

        page = browser.newPage();
    }

    public Page getPage() {
        return this.page;
    }

    public void tearDown() {
        if(browser != null) browser.close();
        if(playwright != null) playwright.close();
    }
}
