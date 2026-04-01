package com.calc.automation.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.calc.automation.utils.DriverManager;
import io.appium.java_client.MobileBy;
import io.appium.java_client.windows.WindowsDriver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class CalculatorSteps {

    private WindowsDriver driver;

    @Before
    public void setUp() throws Exception {
        driver = DriverManager.createDriver();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the Windows Calculator is open")
    public void theWindowsCalculatorIsOpen() {
        String title = driver.getTitle();
        if (title == null || title.isBlank()) {
            throw new IllegalStateException("Calculator window did not open correctly.");
        }
        clearAll();
    }

    @Given("the Calculator is in {string} mode")
    public void theCalculatorIsInMode(String modeName) {
        clickByAccessibilityId("TogglePaneButton");
        driver.findElement(By.xpath("//*[@Name='" + modeName + "']")).click();
    }

    @When("I calculate {int} {string} {int}")
    public void iCalculate(int firstNumber, String operation, int secondNumber) {
        clickDigit(firstNumber);
        clickOperation(operation);
        clickDigit(secondNumber);
        pressNamedButton("=");
    }

    @When("I calculate the following sequence:")
    public void iCalculateTheFollowingSequence(DataTable dataTable) {
        List<String> tokens = dataTable.asList();
        for (String token : tokens) {
            pressToken(token);
        }
        pressNamedButton("=");
    }

    @When("I enter {string}")
    public void iEnter(String value) {
        for (char character : value.toCharArray()) {
            pressToken(String.valueOf(character));
        }
    }

    @When("I press {string}")
    public void iPress(String buttonName) {
        pressNamedButton(buttonName);
    }

    @When("I press the following buttons:")
    public void iPressTheFollowingButtons(DataTable dataTable) {
        for (String buttonName : dataTable.asList()) {
            pressNamedButton(buttonName);
        }
    }

    @Then("the result should be {string}")
    public void theResultShouldBe(String expectedResult) {
        assertEquals(expectedResult, getDisplayedResult());
    }

    @Then("the display should contain {string}")
    public void theDisplayShouldContain(String expectedText) {
        assertTrue(getDisplayedText().contains(expectedText),
                "Expected display to contain '" + expectedText + "' but was '" + getDisplayedText() + "'");
    }

    private void clickDigit(int number) {
        for (char digit : String.valueOf(number).toCharArray()) {
            pressToken(String.valueOf(digit));
        }
    }

    private void clickOperation(String operation) {
        switch (operation) {
            case "+":
                clickByAccessibilityId("plusButton");
                break;
            case "-":
                clickByAccessibilityId("minusButton");
                break;
            case "*":
                clickByAccessibilityId("multiplyButton");
                break;
            case "/":
                clickByAccessibilityId("divideButton");
                break;
            default:
                throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }

    private void pressToken(String token) {
        switch (token) {
            case "+":
            case "-":
            case "*":
            case "/":
                clickOperation(token);
                break;
            case ".":
                clickByAccessibilityId("decimalSeparatorButton");
                break;
            default:
                if (token.matches("\\d+")) {
                    for (char digit : token.toCharArray()) {
                        clickByAccessibilityId("num" + digit + "Button");
                    }
                    return;
                }
                throw new IllegalArgumentException("Unsupported token: " + token);
        }
    }

    private void pressNamedButton(String buttonName) {
        switch (buttonName) {
            case "+":
            case "-":
            case "*":
            case "/":
                clickOperation(buttonName);
                break;
            case "=":
                clickByAccessibilityId("equalButton");
                break;
            case "%":
                clickFirst(
                        () -> clickByAccessibilityId("percentButton"),
                        () -> clickByName("Percent"));
                break;
            case "sqrt":
                clickByAccessibilityId("squareRootButton");
                break;
            case "1/x":
                clickByAccessibilityId("invertButton");
                break;
            case "C":
                clickFirst(
                        () -> clickByAccessibilityId("clearButton"),
                        () -> clickByName("Clear"));
                break;
            case "CE":
                clickFirst(
                        () -> clickByAccessibilityId("clearEntryButton"),
                        () -> clickByName("Clear entry"));
                break;
            case "backspace":
                clickFirst(
                        () -> clickByAccessibilityId("backSpaceButton"),
                        () -> clickByName("Backspace"));
                break;
            case "MS":
                clickFirst(
                        () -> clickByName("Memory store"),
                        () -> clickByName("Store in memory"));
                break;
            case "MR":
                clickFirst(
                        () -> clickByName("Memory recall"),
                        () -> clickByName("Recall memory"));
                break;
            case "MC":
                clickFirst(
                        () -> clickByName("Memory clear"),
                        () -> clickByName("Clear memory"));
                break;
            case "M+":
                clickFirst(
                        () -> clickByName("Memory add"),
                        () -> clickByName("Add to memory"));
                break;
            case "log":
                clickFirst(
                        () -> clickByAccessibilityId("logBase10Button"),
                        () -> clickByName("Common logarithm"));
                break;
            default:
                throw new IllegalArgumentException("Unsupported button: " + buttonName);
        }
    }

    private String getDisplayedResult() {
        String result = getDisplayedText()
                .replace("Display is", "")
                .replace(",", "")
                .trim();
        return result;
    }

    private String getDisplayedText() {
        WebElement calculatorResult = driver.findElement(MobileBy.AccessibilityId("CalculatorResults"));
        return calculatorResult.getText();
    }

    private void clearAll() {
        try {
            clickFirst(
                    () -> clickByAccessibilityId("clearButton"),
                    () -> clickByName("Clear"));
        } catch (Exception ignored) {
            // A fresh Calculator session may start with nothing to clear.
        }
    }

    private void clickByAccessibilityId(String accessibilityId) {
        driver.findElement(MobileBy.AccessibilityId(accessibilityId)).click();
    }

    private void clickByName(String name) {
        driver.findElement(By.xpath("//*[@Name='" + name + "']")).click();
    }

    @SafeVarargs
    private final void clickFirst(Runnable... actions) {
        RuntimeException lastException = null;
        for (Runnable action : Arrays.asList(actions)) {
            try {
                action.run();
                return;
            } catch (NoSuchElementException exception) {
                lastException = exception;
            }
        }
        throw lastException != null ? lastException : new NoSuchElementException("No matching locator was found.");
    }
}
