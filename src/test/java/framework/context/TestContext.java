package framework.context;

import com.microsoft.playwright.Page;
import framework.manager.PageObjectManager;

public class TestContext {
    private final Page page;
    private final PageObjectManager pageObjectManager;

    public TestContext(Page page) {
        this.page = page;
        this.pageObjectManager = new PageObjectManager(page);
    }

    public Page getPage() {
        return page;
    }

    public PageObjectManager getPageObjectManager() {
        return pageObjectManager;
    }
}

