package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;


public class ContactPage extends BasePage {

    public ContactPage(Page page) {
        super(page);
    }

    public void submit() {
        page.locator("a:has-text('Submit')").click();
    }

    public void fillMandatoryFields(String forename, String email, String message) {
        page.locator("#forename").fill(forename);
        page.locator("#email").fill(email);
        page.locator("#message").fill(message);
    }

    public boolean isForenameErrorVisible() {
        Locator locator = page.locator("#forename-err");
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return locator.isVisible();
    }

    public boolean isEmailErrorVisible() {
        Locator locator = page.locator("#email-err");
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return locator.isVisible();
    }

    public boolean isMessageErrorVisible() {
        Locator locator = page.locator("#message-err");
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return locator.isVisible();
    }

    public boolean areMandatoryErrorsHidden() {
        Locator forenameError = page.locator("#forename-err");
        Locator emailError = page.locator("#email-err");
        Locator messageError = page.locator("#message-err");

        forenameError.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        emailError.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        messageError.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        return forenameError.isHidden() && emailError.isHidden() && messageError.isHidden();
    }

    public String waitForSuccessMessage() {
        Locator successAlert = page.locator(".alert-success");
        successAlert.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(30000));
        return successAlert.innerText();
    }
}

