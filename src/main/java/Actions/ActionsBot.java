package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.Random;

public class ActionsBot {

    private final WebDriver driver;     // WebDriver instance
    private final WebDriverWait wait;   // Explicit wait definition

    // Constructor
    public ActionsBot(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void clickOutside(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }

    public void writeText(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
    }

    public void writeNumber(By locator, int number) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(String.valueOf(number));
    }

    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public void clear(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).clear();
    }

    public void setWaitUntilVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void selectAnswerRandomly(By locator, String [] dropdownValues) {
        driver.findElement(locator).click();
        Random rand = new Random();              //taking an object of Random class
        String valueToSelect = dropdownValues[rand.nextInt(dropdownValues.length)];
        // Define the locator dynamically using By
        By optionLocator = By.xpath("//li[.='" + valueToSelect + "']");

        // Then find the element when needed
        driver.findElement(optionLocator).click();
    }

    public void scrollToElement(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(locator)).perform();
    }

    public void uploadFile(By locator, String filePath) {
        driver.findElement(locator).sendKeys(filePath);
    }

    public void answerNumberColumn(int[] numbers, By[] numberCells) {
        for (int i = 0; i < numbers.length; i++) {
            driver.findElement(numberCells[i]).sendKeys(String.valueOf(numbers[i]));
        }
    }

    public void answerTextColumn(String[] texts, By[] textCells) {
        for (int i = 0; i < texts.length; i++) {
            driver.findElement(textCells[i]).sendKeys(texts[i]);
        }
    }

    public void answerDDLTableCell(By cellLocator, By overlayDDLInTable, String[] dropddownValuesinTable) {
        driver.findElement(cellLocator).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(overlayDDLInTable));
        Random rand = new Random();              //taking an object of Random class
        String valueToSelect = dropddownValuesinTable[rand.nextInt(dropddownValuesinTable.length)];
        // Define the locator dynamically using By
        By optionLocator = By.xpath("//li[.=' " + valueToSelect + " ']");

        // Then find the element when needed
        driver.findElement(optionLocator).click();
    }

    public void answerManualInTable(By cellLocator,By FirstLevelInDropdownInTable, By LastLevelInDropdownInTable) {
        driver.findElement(cellLocator).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(FirstLevelInDropdownInTable));
        driver.findElement(FirstLevelInDropdownInTable).click();
        driver.findElement(LastLevelInDropdownInTable).click();
    }

    public boolean isMessageDisplayed(By MessageLocator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MessageLocator));
        return driver.findElement(MessageLocator).isDisplayed();
    }


}
