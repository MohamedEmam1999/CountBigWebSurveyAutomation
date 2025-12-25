package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class M_ThankYouPage {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By thanksMessage = By.xpath("//div[contains(@class,'content-parg') and (contains(text(),'شكرا') or contains(text(),'Thank you'))]");
    public M_ThankYouPage(WebDriver driver){
        this.bot = new ActionsBot(driver);
        this.driver = driver;
    }
    public boolean isThankYouMessageDisplayed(){
        return bot.isMessageDisplayed(thanksMessage);
    }


}
