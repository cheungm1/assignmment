package framework.pages;

import com.microsoft.playwright.Page;
import framework.config.TestConfig;

public class HomePage extends BasePage {

    public HomePage(Page page) {
        super(page);
    }

    public void open() {
        page.navigate(TestConfig.getBaseUrl());
    }

    public void goToContactPage() {
        page.getByRole(com.microsoft.playwright.options.AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Contact")).click();
    }

    public void goToShopPage() {
        page.getByRole(com.microsoft.playwright.options.AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Shop").setExact(true)).click();
    }
}

