package com.corzaar.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;
import org.junit.Assert;

public class LoginStepDefinition {

	WebDriver driver;
	WebDriverWait wait;

	@Given("User open chrome browser")
	public void user_opens_chrome_browser() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		System.out.println("Chrome launched sucessfully");
	}

	@When("user enters Corzaar application URL")
	public void user_enters_corzaar_application_url() {
		System.out.println("Opening Corzaar application...");
		driver.get("https://d3nrr1kapgxnd.cloudfront.net/login?role=admin");
		System.out.println("Corzaar application opened");

	}

	@When("user enters admin email")
	public void user_enters_admin_email() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("super-admin-email"))).clear();

		driver.findElement(By.id("super-admin-email")).sendKeys("admin@corzaar.com");

		System.out.println("Admin email entered");
	}

	@When("user enters admin password")
	public void user_enters_admin_password() {

		driver.findElement(By.cssSelector("input[type='password']")).clear();

		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Admin@123");

		System.out.println("Admin password entered");
	}

	@When("user clicks Authenticate Super-Admin")
	public void user_clicks_authenticate_super_admin() {

		By loginButton = By.xpath("//button[.//span[normalize-space()='Authenticate Super-Admin']]");

		WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(loginButton));

		// Scroll the button into the center of the visible page
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);

		// Wait until the button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(loginButton));

		try {
			driver.findElement(loginButton).click();
		} catch (ElementClickInterceptedException e) {

			System.out.println("Normal click intercepted. Trying JavaScript click.");

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(loginButton));
		}

		System.out.println("Authenticate Super-Admin button clicked");
	}

	@When("user enters 2FA code")
	public void user_enters_2fa_code() {

		// Wait for the 2FA input field
		WebElement otpField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("enter-admin-2fa-code")));

		otpField.clear();
		otpField.sendKeys("123456");

		System.out.println("2FA code entered successfully");
	}

	@When("user clicks Authorize Administrative Session")
	public void user_clicks_authorize_administrative_session() {

		By authorizeButton = By.xpath("//button[.//span[normalize-space()='Authorize Administrative Session']]");

		clickButton(authorizeButton);

		System.out.println("Authorize Administrative Session button clicked");
	}

	private void clickButton(By locator) {

		WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

		wait.until(ExpectedConditions.elementToBeClickable(locator));

		try {
			driver.findElement(locator).click();

		} catch (ElementClickInterceptedException e) {

			System.out.println("Normal click intercepted. Trying JavaScript click.");

			button = driver.findElement(locator);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
		}
	}

	@Then("Admin dashboard should be displayed")
	public void admin_dashboard_should_be_displayed() {

		try {
			wait.until(driver -> !driver.getCurrentUrl().contains("/login"));

		} catch (org.openqa.selenium.TimeoutException e) {

			Assert.fail("Admin dashboard did not open. Current URL: " + driver.getCurrentUrl());
		}

		String currentUrl = driver.getCurrentUrl();

		System.out.println("Current URL: " + currentUrl);

		Assert.assertFalse("Browser is still on the login page", currentUrl.contains("/login"));

		System.out.println("Admin dashboard opened successfully!");
	}


	@Given("Super Admin is on the Institutes Moderation page")
	public void super_admin_is_on_the_institutes_moderation_page() {

	    driver.get("https://d3nrr1kapgxnd.cloudfront.net/admin/institutes");

	    By statusDropdown = By.xpath(
	        "//select[option[@value='all'] and option[@value='approved']]"
	    );

	    wait.until(
	        ExpectedConditions.visibilityOfElementLocated(statusDropdown)
	    );

	    System.out.println("Institute Moderation page opened successfully");
	}


	@When("Super Admin selects {string} from the status filter")
	public void super_admin_selects_from_the_status_filter(String status) {

	    By statusDropdown = By.xpath(
	        "//select[option[@value='all'] and option[@value='approved']]"
	    );

	 // Wait up to 20 seconds for dropdown to become clickable
	    WebElement dropdown = wait.until(
	        ExpectedConditions.elementToBeClickable(statusDropdown)
	    );

	    Select select = new Select(dropdown);

	    // Select the requested status
	    select.selectByVisibleText(status);

	    // Wait up to 10 seconds for selected status verification
	    wait.until(d ->
	        new Select(d.findElement(statusDropdown))
	            .getFirstSelectedOption()
	            .getText()
	            .trim()
	            .equals(status)
	    );

	    System.out.println("Selected status: " + status);
	    System.out.println("Dropdown selection verified successfully");

	}


	@Then("only institutes with {string} status should be displayed")
	public void only_institutes_with_status_should_be_displayed(
	        String expectedStatus) {

	    WebElement dropdown = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//select[option[@value='all'] and option[@value='approved']]")
	        )
	    );

	    Select select = new Select(dropdown);

	    String actualStatus =
	        select.getFirstSelectedOption().getText().trim();

	    Assert.assertEquals(
	        "Status filter verification failed",
	        expectedStatus,
	        actualStatus
	    );

	    System.out.println("Verified selected status: " + actualStatus);
	}
	
	@Given("Super Admin is on the Courses Moderation page")
	public void super_admin_is_on_the_courses_moderation_page() {
		
		driver.get("https://d3nrr1kapgxnd.cloudfront.net/admin/courses");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//h1[contains(text(),'Courses Moderation')]")
	    ));

	    System.out.println("Courses Moderation page opened successfully");
	}

	@When("Super Admin selects {string} from the course status filter")
	public void super_admin_selects_course_status_filter(String status) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    WebElement dropdownElement = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//select[option[@value='all'] and option[@value='published'] and option[@value='under_review'] and option[@value='rejected']]")
	        )
	    );

	    Select dropdown = new Select(dropdownElement);

	    switch (status) {
	        case "All Statuses":
	            dropdown.selectByValue("all");
	            break;

	        case "Published":
	            dropdown.selectByValue("published");
	            break;

	        case "Under Review":
	            dropdown.selectByValue("under_review");
	            break;

	        case "Rejected":
	            dropdown.selectByValue("rejected");
	            break;

	        default:
	            Assert.fail("Invalid course status: " + status);
	    }

	    System.out.println("Selected course status: " + status);
	}

	@Then("the course status filter should display {string}")
	public void course_status_filter_should_display(String expectedStatus) {

	    WebElement dropdownElement = driver.findElement(
	        By.xpath("//select[option[@value='all'] and option[@value='published'] and option[@value='under_review'] and option[@value='rejected']]")
	    );

	    Select dropdown = new Select(dropdownElement);

	    String actualStatus = dropdown.getFirstSelectedOption().getText();

	    Assert.assertEquals(expectedStatus, actualStatus);

	    System.out.println("Verified course status: " + actualStatus);
	}

	@When("Super Admin searches for {string}")
	public void super_admin_searches_for(String courseName) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    WebElement searchBox = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector("input[placeholder='Search programs by title or topic...']")
	        )
	    );

	    searchBox.clear();
	    searchBox.sendKeys(courseName);

	    System.out.println("Course search entered: " + courseName);
	}  
	    @Then("The course search result should display {string}")
	    public void the_course_search_result_should_display(String courseName) {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        WebElement result = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//*[contains(normalize-space(),'" + courseName + "')]")
	            )
	        );

	        Assert.assertTrue(
	            "Course search result not displayed: " + courseName,
	            result.isDisplayed()
	        );

	        System.out.println("Course search result verified: " + courseName);
	    }

	    @When("Super Admin opens the Coupons Approval page")
	    public void super_admin_opens_coupons_approval_page() {

	        driver.get("https://d3nrr1kapgxnd.cloudfront.net/admin/coupons");

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[contains(normalize-space(),'Coupons Approval')]")
	        ));

	        System.out.println("Coupons Approval page opened successfully");
	    }

	    @Then("Coupons Approval page should be displayed")
	    public void coupons_approval_page_should_be_displayed() {

	        WebElement heading = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//h1[contains(normalize-space(),'Coupons Approval')]")
	            )
	        );

	        Assert.assertTrue(
	            "Coupons Approval heading is not displayed",
	            heading.isDisplayed()
	        );

	        Assert.assertTrue(
	            "Incorrect Coupons Approval page",
	            driver.getCurrentUrl().contains("/admin/coupons")
	        );

	        System.out.println("Coupons Approval page verified successfully!");
	    }
 @Given("Super Admin is on the Coupons Approval page")
	    public void super_admin_is_on_the_coupons_approval_page() {

	        driver.get("https://d3nrr1kapgxnd.cloudfront.net/admin/coupons");

	        wait.until(ExpectedConditions.urlContains("/admin/coupons"));

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[contains(normalize-space(),'Coupons Approval')]")
	        ));

	        System.out.println("Coupons Approval page opened successfully");
	    }

@When("Super Admin selects {string} from the coupon status filter")
public void super_admin_selects_coupon_status_filter(String status) {

    WebElement dropdown = driver.findElement(
        By.xpath("//select[.//option[@value='pending']]")
    );

    Select select = new Select(dropdown);

    select.selectByVisibleText(status);

    System.out.println("Selected coupon status: " + status);
}

@Then("the coupon status filter should display {string}")
public void coupon_status_filter_should_display(String expectedStatus) {

    WebElement dropdown = driver.findElement(
        By.xpath("//select[.//option[@value='pending']]")
    );

    Select select = new Select(dropdown);

    String actualStatus = select.getFirstSelectedOption().getText();

    if (!actualStatus.equals(expectedStatus)) {
        throw new AssertionError(
            "Expected: " + expectedStatus + ", Actual: " + actualStatus
        );
    }

    System.out.println("Verified coupon status: " + actualStatus);
}


@When("Super Admin clicks Refund Claims")
public void super_admin_clicks_refund_claims() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement refundClaims = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/admin/refunds']")
        )
    );

    refundClaims.click();

    System.out.println("Refund Claims menu clicked successfully");

    wait.until(ExpectedConditions.urlContains("/admin/refunds"));

    System.out.println("Refund Claims page opened successfully");
}

@Then("Refund Claims page heading should be displayed")
public void refund_claims_page_heading_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    WebElement heading = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h1[normalize-space()='Refund Claims Resolution']")
        )
    );

    System.out.println("Verified heading: " + heading.getText());
}


@Then("Total Claims should be zero")
public void total_claims_should_be_zero() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement totalClaimsElement = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Total Claims:')]")
        )
    );

    String actualText = totalClaimsElement.getText();

    System.out.println("Total Claims text: " + actualText);

    String count = actualText.replaceAll("[^0-9]", "");

    Assert.assertEquals(
        "Expected Total Claims to be zero",
        "0",
        count
    );

    System.out.println("Total Claims verified successfully: 0");
}
@Then("Admin should see Refund Claims page")
public void admin_should_see_refund_claims_page() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    By emptyMessage = By.xpath(
        "//*[contains(normalize-space(.), 'No pending refund requests found')]"
    );

    try {

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emptyMessage)
        );

        Assert.assertTrue(
            "Refund Claims empty message is not visible",
            message.isDisplayed()
        );

        System.out.println("No pending refund requests found.");
        System.out.println("Refund Claims page displayed successfully.");

    } catch (TimeoutException e) {

        Assert.fail(
            "Expected empty-state message was not displayed. Current URL: "
            + driver.getCurrentUrl()
        );
    }
}

@Then("no refund claim records should be displayed")
public void no_refund_claim_records_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement noRecordsMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'No pending refund requests found.')]")
        )
    );

    Assert.assertTrue(
        "No refund claim records message is not displayed",
        noRecordsMessage.isDisplayed()
    );

    System.out.println("No refund claim records verified successfully!");
}
@When("Super Admin clicks Merchant Payouts")
public void super_admin_clicks_merchant_payouts() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement merchantPayouts = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/admin/payouts']")
        )
    );

    merchantPayouts.click();

    System.out.println("Merchant Payouts menu clicked successfully");

    wait.until(ExpectedConditions.urlContains("/admin/payouts"));

    System.out.println("Merchant Payouts page opened successfully");
}
@Then("Merchant Payouts page should be displayed")
public void merchant_payouts_page_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement heading = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h1[normalize-space()='Merchant Payouts & Settlements']")
        )
    );

    Assert.assertTrue(
        "Merchant Payouts page heading is not displayed", heading.isDisplayed()
    );

    System.out.println("Verified heading: " + heading.getText());
}
@When("Super Admin clicks Record Settlement")
public void super_admin_clicks_record_settlement() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement recordSettlement = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//span[normalize-space()='Record Settlement']]")
        )
    );

    recordSettlement.click();

    System.out.println("Record Settlement button clicked successfully");
}
@Then("Record Institute Settlement form should be displayed")
public void record_institute_settlement_form_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement formHeading = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h3[normalize-space()='Record Institute Settlement']")
        )
    );

    Assert.assertTrue(
        "Settlement form heading is not displayed",
        formHeading.isDisplayed()
    );

    Assert.assertTrue(
        driver.findElement(By.id("merchant-/-institute-recipient")).isDisplayed()
    );

    Assert.assertTrue(
        driver.findElement(By.id("settlement-amount-(₹)")).isDisplayed()
    );

    Assert.assertTrue(
        driver.findElement(By.id("bank-neft-/-rtgs-reference-number")).isDisplayed()
    );

    Assert.assertTrue(
        driver.findElement(By.id("settlement-notes-/-memo")).isDisplayed()
    );

    Assert.assertTrue(
        driver.findElement(
            By.xpath("//button[@type='submit']//span[normalize-space()='Log Settlement']")
        ).isDisplayed()
    );

    System.out.println("Record Institute Settlement form verified successfully!");
}
@When("Super Admin selects a Merchant Institute")
public void super_admin_selects_a_merchant_institute() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement dropdown = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.id("merchant-/-institute-recipient")
        )
    );

    Select select = new Select(dropdown);

    select.selectByVisibleText("My Institute (a8ff7c36)");
    
    System.out.println("Selected Merchant Institute: "
            + select.getFirstSelectedOption().getText());
}

@When("Super Admin clicks Audit Trail")
public void super_admin_clicks_audit_trail() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement auditTrail = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/admin/audit-logs']")
        )
    );

    auditTrail.click();

    wait.until(ExpectedConditions.urlContains("/admin/audit-logs"));

    System.out.println("Audit Trail page opened successfully");
}

@Then("Audit Trail page should be displayed")
public void audit_trail_page_should_be_displayed() {

    Assert.assertTrue(
        "Audit Trail page URL is incorrect",
        driver.getCurrentUrl().contains("/admin/audit-logs")
    );

    System.out.println("Audit Trail page verified successfully");
}


@When("Super Admin selects {string} from the audit module filter")
public void super_admin_selects_audit_module_filter(String module) {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    By dropdownLocator = By.xpath(
        "//select[.//option[@value='all']]"
    );

    WebElement dropdown = wait.until(
        ExpectedConditions.visibilityOfElementLocated(dropdownLocator)
    );

    Select select = new Select(dropdown);

    // Print all available dropdown options
    System.out.println("Available Audit Modules:");

    for (WebElement option : select.getOptions()) {
        System.out.println(
            "Text: " + option.getText() +
            " | Value: " + option.getAttribute("value")
        );
    }

    // Match the actual HTML option values
    String optionValue = module.equals("All Modules")
            ? "all"
            : module;

    // Wait until the requested option is available
    wait.until(driver ->
        new Select(driver.findElement(dropdownLocator))
            .getOptions()
            .stream()
            .anyMatch(option ->
                optionValue.equals(option.getAttribute("value"))
            )
    );

    // Select using option value
    select = new Select(driver.findElement(dropdownLocator));
    select.selectByValue(optionValue);

    String selectedModule = select
            .getFirstSelectedOption()
            .getText().trim();

    Assert.assertEquals(module, selectedModule);

    System.out.println("Selected audit module: " + selectedModule);
}

@Then("the audit module filter should display {string}")
public void audit_module_filter_should_display(String expectedModule) {

    WebElement dropdown = driver.findElement(
        By.xpath("//select[option[@value='all' and normalize-space()='All Modules']]")
    );

    String actualModule = new Select(dropdown)
        .getFirstSelectedOption().getText().trim();

    Assert.assertEquals(expectedModule, actualModule);

    System.out.println("Verified audit module: " + actualModule);
}

@Given("Super Admin is on the Audit Trail page")
public void super_admin_is_on_the_audit_trail_page() {

    super_admin_clicks_audit_trail();
}

@When("Super Admin searches for an action log {string}")
public void super_admin_searches_for_action_log(String searchText) {

    WebElement searchBox = driver.findElement(
        By.xpath("//input[@placeholder='Search action logs...']")
    );

    searchBox.clear();
    searchBox.sendKeys(searchText);

    System.out.println("Audit search entered: " + searchText);
}

@Then("the audit search result should display {string}")
public void audit_search_result_should_display(String expectedText) {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement result = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(translate(normalize-space(.), " +
                "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), " +
                "'" + expectedText.toLowerCase() + "')]")
        )
    );

    Assert.assertTrue(
        "Expected audit search result not displayed: " + expectedText,
        result.isDisplayed()
    );

    System.out.println("Audit search result verified: " + expectedText);
}

@When("Super Admin clicks Student Cashouts")
public void super_admin_clicks_student_cashouts() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    WebElement studentCashouts = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/admin/cashouts']")
        )
    );

    studentCashouts.click();

    wait.until(ExpectedConditions.urlContains("/admin/cashouts"));

    System.out.println("Student Cashouts page opened successfully");
}

@Then("Student Cashouts page should be displayed")
public void student_cashouts_page_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.urlContains("/admin/cashouts"));

    Assert.assertTrue(
        "Student Cashouts page URL is incorrect",
        driver.getCurrentUrl().contains("/admin/cashouts")
    );

    System.out.println("Student Cashouts page verified successfully!");
}


@Then("Total Cashouts should be zero")
public void total_cashouts_should_be_zero() {

    WebDriverWait cashoutWait =
        new WebDriverWait(driver, Duration.ofSeconds(15));

    By cashoutMessage = By.xpath(
        "//td[contains(.,'No cashout requests found.')]"
    );

    WebElement message = cashoutWait.until(
        ExpectedConditions.visibilityOfElementLocated(cashoutMessage)
    );

    Assert.assertTrue(message.isDisplayed());

    System.out.println("No cashout requests found.");
    System.out.println("Total Cashouts verified successfully: 0");
}
@When("user clicks Logout button")
public void user_clicks_logout_button() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement logoutButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//*[name()='svg' and contains(@class,'lucide-log-out')]/ancestor::button")
        )
    );

    logoutButton.click();

    System.out.println("Logout button clicked successfully");
}
@Then("Super Admin login page should be displayed")
public void super_admin_login_page_should_be_displayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.id("super-admin-email")
        )
    );

    System.out.println("Super Admin successfully logged out");
}
@After
public void tearDown() {
	if (driver != null) {
		driver.quit();
		driver = null;
	}
}
}
