package be.ward.input;

import be.ward.PlaywrightFactory;
import org.junit.jupiter.api.*;

import java.util.List;


public class InputTest {
    PlaywrightFactory playwrightFactory;

    @BeforeEach
    public void createPlaywright() {
        this.playwrightFactory = new PlaywrightFactory();
        this.playwrightFactory.setUp();
    }

    @AfterEach
    public void destroyPlaywright() {
        this.playwrightFactory.tearDown();
    }

    @Test
    public void fillInInput() {
        playwrightFactory.getPage().navigate("https://material.angular.dev/components/input/examples");
        Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[1]/div/div[2]/input-clearable-example/mat-form-field"));
        input.fill("hello");
        Assertions.assertEquals("hello", input.getText());
    }

    @Test
    public void appendInput() {
        playwrightFactory.getPage().navigate("https://material.angular.dev/components/input/examples");
        Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[1]/div/div[2]/input-clearable-example/mat-form-field"));
        input.fill("hello")
                .appendText(" world");
        Assertions.assertEquals("hello world", input.getText());
    }

    @Nested
    class ClearTextTests {
        private Input input;

        @BeforeEach
        public void initInput() {
            playwrightFactory.getPage().navigate("https://material.angular.dev/components/input/examples");
            input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[1]/div/div[2]/input-clearable-example/mat-form-field"));
        }

        @Test
        public void clearTextWithoutFilling() {
            input.clear();
            Assertions.assertEquals("", input.getText());
        }

        @Test
        public void clearTextAfterFilling() {
            input.fill("hallo")
                    .clear();
            Assertions.assertEquals("", input.getText());

        }
    }

    @Nested
    class HintTests {
        @BeforeEach
        public void initPage() {
            playwrightFactory.getPage().navigate("https://material.angular.dev/components/input/examples");
        }

        @Test
        public void getHintsOfInputFieldWithHint() {
            Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[6]/div/div[2]/input-hint-example/form/mat-form-field"));
            Assertions.assertEquals(List.of("Don't disclose personal info", "0 / 256"), input.getHints());
        }

        @Test
        void getHintsOfInputFieldWithoutHints() {
            Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[1]/div/div[2]/input-clearable-example/mat-form-field"));
            Assertions.assertEquals(List.of(), input.getHints());
        }
    }

    @Nested
    class ErrorTests {
        @BeforeEach
        public void initPage() {
            playwrightFactory.getPage().navigate("https://material.angular.dev/components/input/examples");
        }

        @Test
        public void getHintsOfInputFieldWithError() {
            Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[3]/div/div[2]/input-errors-example/form/mat-form-field"));
            input.fill("test")
                    .blur();
            Assertions.assertEquals("Please enter a valid email address", input.getError());
        }

        @Test
        public void getErrorOfInputFieldWithErrorSolved() {
            Input input = new Input(playwrightFactory.getPage().locator("//html/body/material-docs-app/app-component-sidenav/mat-sidenav-container/mat-sidenav-content/div/div/main/app-component-viewer/div/mat-tab-nav-panel/component-examples/example-viewer[3]/div/div[2]/input-errors-example/form/mat-form-field"));
            input.fill("test@test")
                    .blur();
            Assertions.assertNull(input.getError());
        }

    }
}
