package framework.hooks;

import com.microsoft.playwright.Page;
import framework.context.TestContext;
import framework.factory.PlaywrightFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private static final ThreadLocal<TestContext> TEST_CONTEXT = new ThreadLocal<>();

    @Before
    public void setUp() {
        Page page = PlaywrightFactory.initPage();
        TEST_CONTEXT.set(new TestContext(page));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && TEST_CONTEXT.get() != null) {
            byte[] screenshot = TEST_CONTEXT.get().getPage().screenshot(
                    new Page.ScreenshotOptions().setFullPage(true));
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
        PlaywrightFactory.closeBrowser();
        TEST_CONTEXT.remove();
    }

    public static TestContext getContext() {
        return TEST_CONTEXT.get();
    }
}

