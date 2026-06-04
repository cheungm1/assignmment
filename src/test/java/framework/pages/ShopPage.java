package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ShopPage extends BasePage {

    public ShopPage(Page page) {
        super(page);
    }

    public void buyProduct(String productName, int quantity) {
        Locator productCard = page.locator("li.product").filter(
                new Locator.FilterOptions().setHasText(productName)).first();
        Locator buyButton = productCard.locator("a:has-text('Buy')");

        for (int i = 0; i < quantity; i++) {
            buyButton.click();
        }
    }

    public void goToCart() {
        page.locator("a:has-text('Cart')").click();
    }
}

