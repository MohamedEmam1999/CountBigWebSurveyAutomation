package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class A_WelcomePage {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By startButton = By.xpath("//button[@class='primary-button']");
    private final By clientLogo = By.className("client-logos");

    public A_WelcomePage(WebDriver driver){
        this.bot = new ActionsBot(driver);
        this.driver = driver;
    }

    public void waitForPageToLoad(){
        bot.setWaitUntilVisible(clientLogo);
    }

    public B_QuestionsPage clickStartButton(){
        bot.click(startButton);
        return new B_QuestionsPage(driver);  // Fluent Pattern,Return the next page object for method chaining
    }
}
