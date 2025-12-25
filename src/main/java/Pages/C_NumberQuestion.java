package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class C_NumberQuestion {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By firstNumberQuestion = By.xpath("(//input[@type='number'])[1]");
    private final By outsideClickArea = By.tagName("body");
    private By errorMessage = By.xpath("//span[@title='Number is less than 10']");

    public C_NumberQuestion(WebDriver driver) {
        this.driver = driver;
        this.bot = new ActionsBot(driver);
    }

    public void answerFirstNumberQuestion(int number) {
        bot.writeNumber(firstNumberQuestion, number);
    }

    public String getErrorMessageText() {
        return bot.getText(errorMessage);
    }

    public void clickOutside() {
        bot.click(outsideClickArea);
    }

    public void clearFirstNumberQuestion() {
        bot.clear(firstNumberQuestion);
    }

    public void takingScreenshot() {
        File Src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File Dest = new File("src/main/resources/screenshotError2.png");
        try {
            org.openqa.selenium.io.FileHandler.copy(Src, Dest);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void verifyErrorMessageDisplayedToTakeScreenshot() {
        if (bot.getText(errorMessage).equals("Number is less than 10")) {
            takingScreenshot(); // Taking screenshot for the error message
        }
    }


}
