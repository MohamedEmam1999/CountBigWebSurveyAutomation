package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class B_QuestionsPage {

    private final WebDriver driver;
    private final ActionsBot bot;
    private final By backButton = By.className("Back-to-home");
    private final By sendButton = By.xpath("(//button[@class='btn btn-main ng-star-inserted'])[1]");
    private final By confirmButton = By.xpath("/html/body/app-root/app-dialog/form/div/div/div[3]/button");
    private final By moreResponses = By.xpath("/html/body/app-root/app-dialog/form/div/div/div[3]/button[1]");
    private final By finishButton = By.xpath("/html/body/app-root/app-dialog/form/div/div/div[3]/button[2]");


    public B_QuestionsPage(WebDriver driver) {
        this.driver = driver;
        this.bot = new ActionsBot(driver);
    }

    public void waitForPageToLoad() {
       bot.setWaitUntilVisible(backButton);
    }

    public By getBackButton() {
        return backButton;
    }

    public void clickSendButton(){
        bot.click(sendButton);
    }

    public K_TreePage clickConfirmButton(){
        bot.click(confirmButton);
        return new K_TreePage(driver);
    }

    public void clickMoreResponses() {
        bot.click(moreResponses);
    }

    public void clickFinishButton() {
        bot.click(finishButton);
    }

}

