package framework.pages;

import com.microsoft.playwright.Page;

import java.math.BigDecimal;

public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected BigDecimal parseCurrency(String value) {
        String normalized = value.replace("$", "").replace(",", "").trim();
        if (normalized.contains(":")) {
            normalized = normalized.substring(normalized.indexOf(':') + 1).trim();
        }
        return new BigDecimal(normalized);
    }
}

