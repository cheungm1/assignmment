package framework.manager;

import com.microsoft.playwright.Page;
import framework.pages.CartPage;
import framework.pages.ContactPage;
import framework.pages.HomePage;
import framework.pages.ShopPage;

public class PageObjectManager {
    private final Page page;
    private HomePage homePage;
    private ContactPage contactPage;
    private ShopPage shopPage;
    private CartPage cartPage;

    public PageObjectManager(Page page) {
        this.page = page;
    }

    public HomePage homePage() {
        if (homePage == null) {
            homePage = new HomePage(page);
        }
        return homePage;
    }

    public ContactPage contactPage() {
        if (contactPage == null) {
            contactPage = new ContactPage(page);
        }
        return contactPage;
    }

    public ShopPage shopPage() {
        if (shopPage == null) {
            shopPage = new ShopPage(page);
        }
        return shopPage;
    }

    public CartPage cartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(page);
        }
        return cartPage;
    }
}

