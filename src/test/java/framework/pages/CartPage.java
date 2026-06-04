package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.math.BigDecimal;

public class CartPage extends BasePage {

    public CartPage(Page page) {
        super(page);
    }

    private Locator rowByProduct(String productName) {
        return page.locator("table.cart-items tbody tr")
                .filter(new Locator.FilterOptions().setHasText(productName))
                .first();
    }

    public BigDecimal getUnitPrice(String productName) {
        String value = rowByProduct(productName).locator("td").nth(1).innerText();
        return parseCurrency(value);
    }

    public int getQuantity(String productName) {
        String value = rowByProduct(productName).locator("td").nth(2).locator("input").inputValue();
        return Integer.parseInt(value.trim());
    }

    public BigDecimal getSubtotal(String productName) {
        String value = rowByProduct(productName).locator("td").nth(3).innerText();
        return parseCurrency(value);
    }

    public BigDecimal getTotal() {
        String value = page.locator(".total").innerText();
        return parseCurrency(value);
    }
}

