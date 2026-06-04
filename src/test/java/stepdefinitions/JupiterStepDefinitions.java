package stepdefinitions;

import framework.hooks.Hooks;
import framework.manager.PageObjectManager;
import framework.pages.CartPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JupiterStepDefinitions {
    private final Map<String, Integer> purchasedQuantities = new LinkedHashMap<>();

    private PageObjectManager pages() {
        return Hooks.getContext().getPageObjectManager();
    }

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        pages().homePage().open();
    }

    @When("I navigate to the contact page")
    public void iNavigateToTheContactPage() {
        pages().homePage().goToContactPage();
    }

    @When("I submit the contact form")
    public void iSubmitTheContactForm() {
        pages().contactPage().submit();
    }

    @Then("I should see mandatory field errors")
    public void iShouldSeeMandatoryFieldErrors() {
        Assertions.assertThat(pages().contactPage().isForenameErrorVisible()).isTrue();
        Assertions.assertThat(pages().contactPage().isEmailErrorVisible()).isTrue();
        Assertions.assertThat(pages().contactPage().isMessageErrorVisible()).isTrue();
    }

    @When("I populate mandatory contact fields with {string} {string} {string}")
    public void iPopulateMandatoryContactFieldsWith(String forename, String email, String message) {
        pages().contactPage().fillMandatoryFields(forename, email, message);
    }

    @Then("mandatory field errors should be gone")
    public void mandatoryFieldErrorsShouldBeGone() {
        Assertions.assertThat(pages().contactPage().areMandatoryErrorsHidden()).isTrue();
    }

    @Then("I should see a successful submission message for {string}")
    public void iShouldSeeASuccessfulSubmissionMessageFor(String forename) {
        String message = pages().contactPage().waitForSuccessMessage();
        Assertions.assertThat(message)
                .contains(forename)
                .contains("we appreciate your feedback");
    }

    @When("I navigate to the shop page")
    public void iNavigateToTheShopPage() {
        pages().homePage().goToShopPage();
    }

    @When("I buy {int} of {string}")
    public void iBuyOf(int quantity, String productName) {
        pages().shopPage().buyProduct(productName, quantity);
        purchasedQuantities.put(productName, quantity);
    }

    @When("I go to the cart page")
    public void iGoToTheCartPage() {
        pages().shopPage().goToCart();
    }

    @Then("the cart should show these line item prices")
    public void theCartShouldShowTheseLineItemPrices(DataTable dataTable) {
        CartPage cartPage = pages().cartPage();
        List<Map<String, String>> expected = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : expected) {
            BigDecimal expectedPrice = new BigDecimal(row.get("price"));
            BigDecimal actualPrice = cartPage.getUnitPrice(row.get("product"));
            Assertions.assertThat(actualPrice).isEqualByComparingTo(expectedPrice);
        }
    }

    @Then("each cart subtotal should be correct")
    public void eachCartSubtotalShouldBeCorrect() {
        CartPage cartPage = pages().cartPage();
        for (Map.Entry<String, Integer> item : purchasedQuantities.entrySet()) {
            String product = item.getKey();
            int expectedQuantity = item.getValue();

            int actualQuantity = cartPage.getQuantity(product);
            Assertions.assertThat(actualQuantity).isEqualTo(expectedQuantity);

            BigDecimal expectedSubtotal = cartPage.getUnitPrice(product).multiply(BigDecimal.valueOf(expectedQuantity));
            BigDecimal actualSubtotal = cartPage.getSubtotal(product);
            Assertions.assertThat(actualSubtotal).isEqualByComparingTo(expectedSubtotal);
        }
    }

    @Then("the cart total should equal the sum of subtotals")
    public void theCartTotalShouldEqualTheSumOfSubtotals() {
        CartPage cartPage = pages().cartPage();

        BigDecimal expectedTotal = purchasedQuantities.keySet().stream()
                .map(cartPage::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Assertions.assertThat(cartPage.getTotal()).isEqualByComparingTo(expectedTotal);
    }
}

