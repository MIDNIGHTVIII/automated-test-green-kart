import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.Assert.assertEquals;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Keyboard.TypeOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class StepDefinitions {
    private static Browser browser;
    private static Page page;
    private String productSearch;
    private String firstProductName;
    private String secondProductName;
    private String thirdProductName;

    String homepageURL = "https://rahulshettyacademy.com/seleniumPractise/#/";
    String cartpageURL = "https://rahulshettyacademy.com/seleniumPractise/#/cart";
    String shippingPageURL = "https://rahulshettyacademy.com/seleniumPractise/#/country";
    String bagIconLocator = "a.cart-icon";

    @BeforeAll
    public static void beforeAll() {
        Playwright playwright = Playwright.create();
        LaunchOptions LaunchOptions = new BrowserType.LaunchOptions().setHeadless(false);
        browser = playwright.chromium().launch(LaunchOptions);
    }

    @Before
    public void before() {
        page =  browser.newPage();
    }

    @After
    public void after() {
        page.close();
    }

    @Given("customer entered greenkart homepage")
    public void customer_entered_greenkart_homepage() {
        page.navigate(homepageURL);
    }

    @And("customer added item to cart")
    public void customer_added_item_to_cart() {
        customer_click_add_item_to_cart();
    }

    @And("customer clicked bag icon")
    public void customer_clicked_bag_icon() {
        customer_click_bag_icon();
    }

    @And("customer added three item to cart")
    public void customer_added_three_item_to_cart() {
        // add 1 Potato
        page.getByText("ADD TO CART").nth(10).click();
        this.firstProductName = page.locator("h4.product-name").nth(10).textContent();
        // add 1 Carrot
        page.getByText("ADD TO CART").nth(4).click();
        this.secondProductName = page.locator("h4.product-name").nth(4).textContent();
        // add 1 Orange
        page.getByText("ADD TO CART").nth(17).click();
        this.thirdProductName = page.locator("h4.product-name").nth(19).textContent();
        page.waitForTimeout(1000);
    }

    @And("customer clicked proceed to checkout")
    public void customer_clicked_proceed_to_checkout() {
        customer_click_proceed_to_checkout();
    }

    @And("customer clicked place order")
    public void customer_clicked_place_order() {
        customer_click_place_order();
    }

    @When("customer click add item to cart")
    public void customer_click_add_item_to_cart() {
        page.getByText("ADD TO CART").nth(10).click();
        page.waitForTimeout(5000);
    }

    @When("customer click incress item add item to cart")
    public void custome_click_incress_item_add_item_to_cart() {
        page.locator("a.increment").nth(10).click();
        page.getByText("ADD TO CART").nth(10).click();
        page.locator(bagIconLocator).click();
        page.waitForTimeout(500);
    }

    @When("customer click bag icon")
    public void customer_click_bag_icon() {
        page.locator(bagIconLocator).click();
        page.waitForTimeout(500);
    }

    @When("customer click remove needless item")
    public void customer_click_remove_needless_item() {
        page.locator("a.product-remove").nth(0).click();
        page.waitForTimeout(500);
    }

    @When("customer click proceed to checkout")
    public void customer_click_proceed_to_checkout() {
        page.getByText("PROCEED TO CHECKOUT").click();
        page.waitForTimeout(500);
    }

    @When("customer search {string}")
    public void customer_search(String word) {
        page.locator("input.search-keyword").click();
        page.keyboard().type(word);
        this.productSearch = page.locator("input.search-keyword").inputValue();
        page.waitForTimeout(1000);
    }

    @When("customer search {string} invalid word")
    public void customer_search_invalid_word(String word) {
        page.locator("input.search-keyword").click();
        page.keyboard().type(word);
        page.waitForTimeout(1000);
    }

    @When("customer click place order")
    public void customer_click_place_order() {
        page.getByText("Place Order").click();
        page.waitForTimeout(500);
    }

    @When("customer fill blank promo code and click apply")
    public void customer_fill_blank_promo_code_and_click_apply() {
        page.locator("button.promobtn").click();
        page.waitForTimeout(2000);
    }

    @When("customer fill {string} invalid promo code and click apply")
    public void customer_fill_invalid_promo_code_and_click_apply(String promoCode) {
        page.locator("input.promocode").click();
        page.keyboard().type(promoCode, new TypeOptions().setDelay(100));
        page.locator("button.promobtn").click();
        page.waitForTimeout(2000);
    }

    @When("customer select Country")
    public void customer_select_Country() {
        page.locator("select").selectOption("United States");
    }

    @When("customer choose country check term&conditions and click proceed button")
    public void customer_choose_country_check_term_conditions_and_click_proceed_button() {
        page.locator("select").selectOption("United States");
        page.locator("input.chkagree").check();
        page.getByText("Proceed").click();
    }

    @When("customer choose country and click proceed button")
    public void customer_choose_country_and_click_proceed_button() {
        page.locator("select").selectOption("United States");
        page.getByText("Proceed").click();
    }

    @When("customer dose not choose country check term&conditions and click proceed button")
    public void customer_dose_not_choose_country_check_term_conditions_and_click_proceed_button() {
        page.locator("input.chkagree").check();
        page.getByText("Proceed").click();
    }

    @Then("the item should be add to cart")
    public void the_item_should_be_add_to_cart() {
        int addeditem = Integer.parseInt(page.locator("strong").nth(0).textContent());
        assertEquals(1, addeditem);
    }

    @Then("the item should be add to cart more than one quantity")
    public void the_item_should_be_add_to_cart_more_than_one_quantity() {
        String quantity = page.locator("p.quantity").nth(0).textContent().replace("Nos. ", "").replace(" ", "");
        assertEquals(2, Integer.parseInt(quantity));
    }

    @Then("bag icon should show item and total amount correctly")
    public void bag_icon_should_show_item_and_total_amount_correctly() {
        int totalAmount = Integer.parseInt(page.locator("p.product-price").nth(11).textContent());
        String quantity = page.locator("p.quantity").nth(0).textContent().replace("No. ", "").replace(" ", "");
        assertEquals(1, Integer.parseInt(quantity));
        assertEquals(22, totalAmount);
    }

    @Then("the item should be remove")
    public void the_item_should_be_remove() {
        assertThat(page.locator("p.product-name")).isHidden();
    }

    @Then("customer should navigate to cart page")
    public void customer_should_navigate_to_cart_page() {
        assertThat(page).hasURL(cartpageURL);
    }

    @Then("display should show only potato product")
    public void display_should_show_only_potato_product() {
        String productName = page.locator("h4.product-name").textContent().replace(" - 1 Kg", "");
        assertEquals(this.productSearch, productName);
    }

    @Then("display should show no product")
    public void display_should_show_no_product() {
        assertThat(page.getByText("Sorry, no products matched your search!")).isVisible();
    }

    @Then("the name of item should match the item that selected")
    public void the_name_of_item_should_match_the_item_that_selected() {
        String firstProduct = page.locator("p.product-name").nth(0).textContent();
        String secondProduct = page.locator("p.product-name").nth(1).textContent();
        String thirdProduct = page.locator("p.product-name").nth(2).textContent();
        // System.out.println(this.firstProductName);
        // System.out.println(this.secondProductName);
        // System.out.println(this.thirdProductName);
        assertEquals(this.firstProductName, firstProduct);
        assertEquals(this.secondProductName, secondProduct);
        assertEquals(this.thirdProductName, thirdProduct);
    }

    @Then("total quantity and total amount should correct")
    public void total_quantity_and_total_amount_should_correct() {
        String firstProductQuantity = page.locator("p.quantity").nth(0).textContent();
        String secondProductQuantity = page.locator("p.quantity").nth(1).textContent();
        String thirdProductQuantity = page.locator("p.quantity").nth(2).textContent();
        String firstProductPrice = page.locator("p.amount").nth(0).textContent();
        String secondProductPrice = page.locator("p.amount").nth(2).textContent();
        String thirdProductPrice = page.locator("p.amount").nth(4).textContent();
        String actualTotalAmount = page.locator("span.totAmt").textContent().replace(" ","");

        int totalQuantity = Integer.parseInt(firstProductQuantity) + Integer.parseInt(secondProductQuantity) + Integer.parseInt(thirdProductQuantity);
        double totalAmount = Double.parseDouble(firstProductPrice) + Double.parseDouble(secondProductPrice) + Double.parseDouble(thirdProductPrice);
        assertEquals(3, totalQuantity);
        assertEquals(totalAmount, Double.parseDouble(actualTotalAmount), 0);
        // System.out.println("1:" + firstProductPrice);
        // System.out.println("2:" + secondProductPrice);
        // System.out.println("3:" + thirdProductPrice);
        // System.out.println("total: " + totalAmount);
    }

    @Then("customer should navigate to shipping info page")
    public void customer_should_navigate_to_shipping_info_page() {
        assertThat(page).hasURL(shippingPageURL);
    }

    @Then("display should show invalid code")
    public void display_should_show_invalid_code() {
        assertThat(page.locator("span.promoinfo")).isVisible();
    }

    @Then("select box should show united states")
    public void select_box_should_show_united_states() {
        String selectedCountry = page.locator("select").inputValue().toString();
        assertEquals("United States", selectedCountry);
    }

    @Then("display should show successful message")
    public void display_should_show_successful_message() {
        assertThat(page.getByText("Thank you")).isVisible();
    }

    @Then("display should show please accept Terms&Conditions")
    public void display_should_show_please_accept_Terms_Conditions() {
        assertThat(page.getByText("Please accept Terms & Conditions - Required")).isVisible();
    }

    @Then("display should show please choose country")
    public void display_should_show_please_choose_country() {
        assertThat(page.getByText("Please choose your country")).isVisible();
    }
}
